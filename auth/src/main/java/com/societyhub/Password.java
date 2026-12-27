package com.societyhub;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Map;

@WebServlet("/api/password")
public class Password extends HttpServlet {
  @Override protected void doPost(HttpServletRequest req, HttpServletResponse out) throws IOException {
    int status = 200;
    String error = null;
    try {
      String[] user = null;
      if (req.getCookies() != null)
        for (var c : req.getCookies()) if (c.getName().equals("token")) user = Token.read(c.getValue());
      if (user == null || !String.valueOf(req.getContentType()).startsWith("application/json")) {
        status = 401; error = "Log in to continue";
      } else {
        var b = new Gson().fromJson(req.getReader(), JsonObject.class);
        String old = b.get("current").getAsString(), next = b.get("next").getAsString();
        var row = Dao.query("SELECT password_hash FROM users WHERE id=?", user[0]).get(0);
        if (!Passwords.matches(old, (String) row.get("password_hash"))) { status = 400; error = "Current password is wrong"; }
        else if (next.length() < 8) { status = 400; error = "Use at least 8 characters"; }
        else Dao.update("UPDATE users SET password_hash=? WHERE id=?", Passwords.hash(next), user[0]);
      }
    } catch (Exception e) { log("Password change failed", e); status = 500; error = "The server could not complete this"; }
    out.setStatus(status);
    out.setContentType("application/json");
    out.getWriter().write(new Gson().toJson(error == null ? Map.of() : Map.of("error", error)));
  }
}
