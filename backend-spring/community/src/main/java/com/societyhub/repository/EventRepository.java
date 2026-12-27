package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Event;

public interface EventRepository extends JpaRepository<Event, Integer> {}
