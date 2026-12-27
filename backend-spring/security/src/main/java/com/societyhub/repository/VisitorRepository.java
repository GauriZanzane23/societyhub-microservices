package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Visitor;

public interface VisitorRepository extends JpaRepository<Visitor, Integer> {}
