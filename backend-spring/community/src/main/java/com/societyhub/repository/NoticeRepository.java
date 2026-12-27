package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Notice;

public interface NoticeRepository extends JpaRepository<Notice, Integer> {}
