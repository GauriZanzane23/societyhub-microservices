package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Staff;

public interface StaffRepository extends JpaRepository<Staff, Integer> {}
