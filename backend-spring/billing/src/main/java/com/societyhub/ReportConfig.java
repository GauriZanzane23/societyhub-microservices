package com.societyhub;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.*;

@Configuration
public class ReportConfig {
  @Bean ServletRegistrationBean<HttpServlet> report(ReportDao dao) {
    HttpServlet servlet = new HttpServlet() {
      @Override protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if (!"ADMIN".equals(req.getAttribute("role"))) { res.sendError(403); return; }
        res.setContentType("text/plain;charset=UTF-8");
        try { res.getWriter().write(String.join("\n", dao.totals())); }
        catch (SQLException e) { throw new ServletException(e); }
      }
    };
    return new ServletRegistrationBean<>(servlet, "/api/dues-report");
  }
}
