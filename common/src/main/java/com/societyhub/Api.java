package com.societyhub;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class Api extends HttpServlet {
  public record Res(String table, List<String> cols, boolean owned, boolean residentCreates) {}
  final Gson gson = new Gson();

  final Map<String, Res> resources;
  protected Api(Map<String, Res> resources) {
    this.resources = resources;
    Db.name = getClass().getSimpleName().replace("Service", "").toLowerCase();
  }

  @Override protected void service(HttpServletRequest req, HttpServletResponse out) throws IOException {
    try {
      String[] p = Objects.toString(req.getPathInfo(), "/").substring(1).split("/");
      String method = req.getMethod();
      // Requiring JSON blocks cross-site form posts.
      if (!method.equals("GET") && !Objects.toString(req.getContentType(), "").startsWith("application/json")) {
        send(out, 415, Map.of("error", "Send JSON")); return;
      }
      JsonObject body = method.equals("POST") || method.equals("PUT") ? gson.fromJson(req.getReader(), JsonObject.class) : null;
      if (open(p[0], method, body, out)) return;
      String[] user = null;
      if (req.getCookies() != null)
        for (var c : req.getCookies()) if (c.getName().equals("token")) user = Token.read(c.getValue());
      if (user == null) { send(out, 401, Map.of("error", "Log in to continue")); return; }
      Res r = resources.get(p[0]);
      if (r == null) { send(out, 404, Map.of("error", "Not found")); return; }
      boolean admin = "ADMIN".equals(user[1]);
      Object uid = user[0];
      boolean allowed = admin
          || (method.equals("GET") && !p[0].equals("residents"))
          || (method.equals("POST") && r.residentCreates());
      if (!allowed) { send(out, 403, Map.of("error", "Admins only")); return; }

      if (method.equals("GET")) {
        String sql = "SELECT id," + String.join(",", r.cols()) + " FROM " + r.table();
        if (p[0].equals("residents")) sql += " WHERE role='RESIDENT'";
        boolean mine = r.owned() && !admin;
        if (mine) sql += " WHERE resident_id=?";
        sql += " ORDER BY id DESC";
        send(out, 200, mine ? Dao.query(sql, uid) : Dao.query(sql));
      } else if (method.equals("DELETE") && p.length == 2) {
        Dao.update("DELETE FROM " + r.table() + " WHERE id=?" + (p[0].equals("residents") ? " AND role='RESIDENT'" : ""), p[1]);
        send(out, 200, Map.of());
      } else if (method.equals("POST") || (method.equals("PUT") && p.length == 2)) {
        var cols = new ArrayList<String>();
        var vals = new ArrayList<Object>();
        for (String c : r.cols()) {
          if (!body.has(c) || (!admin && (c.equals("status") || c.equals("resident_id") || c.equals("amount") || c.equals("pay_mode")))) continue;
          String v = body.get(c).isJsonNull() ? "" : body.get(c).getAsString().trim();
          cols.add(c); vals.add(v.isEmpty() ? null : v);
        }
        if (!admin) { cols.add("resident_id"); vals.add(uid); }
        if (p[0].equals("residents") && method.equals("POST")) {
          String pw = body.has("password") ? body.get("password").getAsString() : "";
          if (pw.length() < 8) { send(out, 400, Map.of("error", "Password needs at least 8 characters")); return; }
          cols.add("password_hash"); vals.add(Passwords.hash(pw));
        }
        if (cols.isEmpty()) { send(out, 400, Map.of("error", "Nothing to save")); return; }
        if (method.equals("POST")) {
          Dao.update("INSERT INTO " + r.table() + "(" + String.join(",", cols) + ") VALUES("
              + String.join(",", Collections.nCopies(cols.size(), "?")) + ")", vals.toArray());
        } else {
          vals.add(p[1]);
          Dao.update("UPDATE " + r.table() + " SET " + String.join("=?,", cols) + "=? WHERE id=?"
              + (p[0].equals("residents") ? " AND role='RESIDENT'" : ""), vals.toArray());
        }
        send(out, 200, Map.of());
      } else send(out, 405, Map.of("error", "Not supported"));
    } catch (SQLIntegrityConstraintViolationException | SQLDataException e) {
      send(out, 400, Map.of("error", "Check the values: something is missing, invalid or already used"));
    } catch (Exception e) {
      log("Request failed", e);
      send(out, 500, Map.of("error", "The server could not complete this"));
    }
  }

  /** Lets a service handle requests that need no token, such as login. */
  protected boolean open(String path, String method, JsonObject body, HttpServletResponse out) throws Exception { return false; }

  protected void send(HttpServletResponse out, int status, Object data) throws IOException {
    out.setStatus(status);
    out.setContentType("application/json;charset=UTF-8");
    out.getWriter().write(gson.toJson(data));
  }
}
