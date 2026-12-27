package com.societyhub;
import jakarta.servlet.http.HttpServletRequest;
import java.util.*;
import org.springframework.web.bind.annotation.*;

/** Maps HTTP requests to the service layer. */
public abstract class CrudController<T> {
  private final CrudService<T> service;
  protected CrudController(CrudService<T> service) { this.service = service; }

  private static boolean admin(HttpServletRequest req) { return "ADMIN".equals(req.getAttribute("role")); }
  private static Integer uid(HttpServletRequest req) { return (Integer) req.getAttribute("uid"); }

  @GetMapping
  public List<T> list(HttpServletRequest req) { return service.list(admin(req), uid(req)); }

  @PostMapping
  public T create(@RequestBody Map<String, Object> body, HttpServletRequest req) {
    return service.create(body, admin(req), uid(req));
  }

  @PutMapping("/{id}")
  public T update(@PathVariable int id, @RequestBody Map<String, Object> body, HttpServletRequest req) {
    return service.update(id, body, admin(req), uid(req));
  }

  @DeleteMapping("/{id}")
  public Map<String, Object> delete(@PathVariable int id, HttpServletRequest req) {
    service.delete(id, admin(req));
    return Map.of();
  }
}
