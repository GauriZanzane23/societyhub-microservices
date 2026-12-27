package com.societyhub;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/** Runs before every request and checks the signed login cookie. */
@Component
public class AuthFilter extends OncePerRequestFilter {
  public AuthFilter(@Value("${token.secret}") String secret) { Token.secret = secret; }

  @Override protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
      throws ServletException, IOException {
    String path = req.getRequestURI();
    if (!path.equals("/api/login") && !path.equals("/api/logout")) {
      String[] user = null;
      if (req.getCookies() != null)
        for (var c : req.getCookies()) if (c.getName().equals("token")) user = Token.read(c.getValue());
      if (user == null) {
        res.setStatus(401);
        res.setContentType("application/json");
        res.getWriter().write("{\"error\":\"Log in to continue\"}");
        return;
      }
      req.setAttribute("uid", Integer.valueOf(user[0]));
      req.setAttribute("role", user[1]);
    }
    chain.doFilter(req, res);
  }
}
