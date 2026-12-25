package com.societyhub;
import com.google.gson.JsonObject;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.annotation.WebServlet;
import java.util.*;

@WebServlet(value = "/api/*", loadOnStartup = 1)
public class AuthService extends Api {
  public AuthService() {
    super(Map.of(
        "residents", new Res("users", List.of("name","email","flat_no","phone"), false, false)));
  }

  @Override public void init() {
    try {
      Dao.update("INSERT INTO users(name,email,password_hash,role) VALUES('Admin','admin@example.com',?,'ADMIN') ON DUPLICATE KEY UPDATE password_hash=VALUES(password_hash)",
          Passwords.hash(Config.get("admin.password")));
    } catch (Exception e) { log("Could not set up admin", e); }
  }

  @Override protected boolean open(String path, String method, JsonObject b, HttpServletResponse out) throws Exception {
    if (path.equals("logout") && method.equals("POST")) {
      cookie(out, "", 0); send(out, 200, Map.of()); return true;
    }
    if (!path.equals("login") || !method.equals("POST")) return false;
    var rows = Dao.query("SELECT * FROM users WHERE email=?", b.get("email").getAsString());
    if (rows.isEmpty() || !Passwords.matches(b.get("password").getAsString(), (String) rows.get(0).get("password_hash"))) {
      send(out, 401, Map.of("error", "Wrong email or password")); return true;
    }
    var u = rows.get(0);
    cookie(out, Token.create(u.get("id"), u.get("role")), 8 * 3600);
    send(out, 200, Map.of("name", u.get("name"), "role", u.get("role")));
    return true;
  }

  void cookie(HttpServletResponse out, String value, int age) {
    out.addHeader("Set-Cookie", "token=" + value + "; Path=/; Max-Age=" + age + "; HttpOnly; SameSite=Strict");
  }
}
