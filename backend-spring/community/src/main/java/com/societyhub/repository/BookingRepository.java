package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {}
