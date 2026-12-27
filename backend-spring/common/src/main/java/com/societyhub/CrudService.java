package com.societyhub;
import java.util.*;
import java.util.function.Supplier;
import org.springframework.beans.PropertyAccessorFactory;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.format.support.DefaultFormattingConversionService;

/** Business rules shared by every resource. */
public abstract class CrudService<T> {
  private final JpaRepository<T, Integer> repository;
  private final Supplier<T> factory;
  private final Set<String> fields;
  private final boolean owned, residentCreates;

  protected CrudService(JpaRepository<T, Integer> repository, Supplier<T> factory, String fields,
      boolean owned, boolean residentCreates) {
    this.repository = repository;
    this.factory = factory;
    this.fields = Set.of(fields.split(","));
    this.owned = owned;
    this.residentCreates = residentCreates;
  }

  public static void requireAdmin(boolean admin) { if (!admin) throw new ApiException(403, "Admins only"); }

  protected T example(boolean admin, Integer uid) {
    T probe = factory.get();
    if (owned && !admin) PropertyAccessorFactory.forBeanPropertyAccess(probe).setPropertyValue("residentId", uid);
    return probe;
  }

  protected void beforeCreate(T entity, Map<String, Object> body) {}

  public List<T> list(boolean admin, Integer uid) {
    return repository.findAll(Example.of(example(admin, uid)), Sort.by(Sort.Direction.DESC, "id"));
  }

  public T create(Map<String, Object> body, boolean admin, Integer uid) {
    if (!residentCreates) requireAdmin(admin);
    T entity = factory.get();
    beforeCreate(entity, body);
    return save(entity, body, admin, uid);
  }

  public T update(int id, Map<String, Object> body, boolean admin, Integer uid) {
    requireAdmin(admin);
    return save(find(id), body, admin, uid);
  }

  public void delete(int id, boolean admin) {
    requireAdmin(admin);
    repository.delete(find(id));
  }

  private T find(int id) { return repository.findById(id).orElseThrow(() -> new ApiException(404, "Not found")); }

  private T save(T entity, Map<String, Object> body, boolean admin, Integer uid) {
    var target = PropertyAccessorFactory.forBeanPropertyAccess(entity);
    target.setConversionService(new DefaultFormattingConversionService());
    body.forEach((key, value) -> {
      if (!fields.contains(key)) return;
      if (!admin && Set.of("status", "resident_id", "amount", "pay_mode").contains(key)) return;
      var parts = key.split("_");
      String name = parts.length == 1 ? key : parts[0] + Character.toUpperCase(parts[1].charAt(0)) + parts[1].substring(1);
      String text = value == null ? "" : value.toString().trim();
      target.setPropertyValue(name, text.isEmpty() ? null : text);
    });
    if (owned && !admin) target.setPropertyValue("residentId", uid);
    return repository.save(entity);
  }
}
