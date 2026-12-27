package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.User;
import com.societyhub.repository.UserRepository;
import java.util.Map;

@Service
public class ResidentService extends CrudService<User> {
  public ResidentService(UserRepository repository) {
    super(repository, User::new, "name,email,flat_no,phone", false, false);
  }

  @Override protected User example(boolean admin, Integer uid) {
    requireAdmin(admin);
    var probe = new User();
    probe.setRole("RESIDENT");
    return probe;
  }

  @Override protected void beforeCreate(User user, Map<String, Object> body) {
    var password = String.valueOf(body.getOrDefault("password", ""));
    if (password.length() < 8) throw new ApiException(400, "Password needs at least 8 characters");
    user.setRole("RESIDENT");
    user.setPasswordHash(Passwords.hash(password));
  }
}
