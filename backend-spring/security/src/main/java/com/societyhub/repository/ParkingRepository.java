package com.societyhub.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.societyhub.entity.Parking;

public interface ParkingRepository extends JpaRepository<Parking, Integer> {}
