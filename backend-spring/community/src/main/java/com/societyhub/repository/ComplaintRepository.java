package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Complaint;

public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {}
