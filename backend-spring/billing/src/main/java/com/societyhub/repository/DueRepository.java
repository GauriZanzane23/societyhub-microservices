package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Due;

public interface DueRepository extends JpaRepository<Due, Integer> {}
