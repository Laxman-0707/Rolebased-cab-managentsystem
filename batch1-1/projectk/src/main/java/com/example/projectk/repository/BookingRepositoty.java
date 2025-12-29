package com.example.projectk.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.projectk.model.Booking;

public interface BookingRepositoty extends JpaRepository<Booking,Long> 
{
    List<Booking>findByHrEmail(String hrEmail);
    List<Booking>findByDriverEmail(String driverEmail);
    List<Booking>findByStatus(String status);
}
