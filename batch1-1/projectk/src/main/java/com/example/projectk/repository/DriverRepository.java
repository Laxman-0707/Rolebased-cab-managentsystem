package com.example.projectk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projectk.model.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    List<Driver> findByCabTypeAndAvailable(String cabType, boolean available);
   Driver findByEmail(String e);
}
