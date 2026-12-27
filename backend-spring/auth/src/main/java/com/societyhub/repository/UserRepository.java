package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
  java.util.Optional<User> findByEmail(String email);
}
