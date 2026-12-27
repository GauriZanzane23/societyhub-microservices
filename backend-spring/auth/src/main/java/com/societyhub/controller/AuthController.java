package com.societyhub.controller;
import com.societyhub.*;
import com.societyhub.entity.User;
import com.societyhub.repository.UserRepository;

import jakarta.servlet.http.*;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {
  private final UserRepository users;
  public AuthController(UserRepository users) { this.users = users; }

  @Bean CommandLineRunner admin(@Value("${admin.password}") String password) {
    return args -> {
      var u = users.findByEmail("admin@example.com").orElseGet(User::new);
      u.setName("Admin"); u.setEmail("admin@example.com"); u.setRole("ADMIN");
      u.setPasswordHash(Passwords.hash(password));
      users.save(u);
    };
  }

  @PostMapping("/login")
  Map<String, String> login(@RequestBody Map<String, String> body, HttpServletResponse res) {
    var u = users.findByEmail(body.get("email"))
        .filter(x -> Passwords.matches(body.get("password"), x.getPasswordHash()))
        .orElseThrow(() -> new ApiException(401, "Wrong email or password"));
    cookie(res, Token.create(u.getId(), u.getRole()), 8 * 3600);
    return Map.of("name", u.getName(), "role", u.getRole());
  }

  @PostMapping("/logout")
  Map<String, Object> logout(HttpServletResponse res) { cookie(res, "", 0); return Map.of(); }

  @PostMapping("/password")
  Map<String, Object> password(@RequestBody Map<String, String> body, HttpServletRequest req) {
    var u = users.findById((Integer) req.getAttribute("uid")).orElseThrow(() -> new ApiException(404, "Not found"));
    if (!Passwords.matches(body.get("current"), u.getPasswordHash())) throw new ApiException(400, "Current password is wrong");
    if (body.get("next").length() < 8) throw new ApiException(400, "Use at least 8 characters");
    u.setPasswordHash(Passwords.hash(body.get("next")));
    users.save(u);
    return Map.of();
  }

  private void cookie(HttpServletResponse res, String value, int age) {
    res.addHeader("Set-Cookie", "token=" + value + "; Path=/; Max-Age=" + age + "; HttpOnly; SameSite=Strict");
  }
}
