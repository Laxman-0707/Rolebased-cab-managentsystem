package com.example.projectk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.projectk.model.Booking;
import com.example.projectk.model.Driver;
import com.example.projectk.repository.BookingRepositoty;
import com.example.projectk.repository.DriverRepository;


@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private BookingRepositoty bookingRepo;

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    @Autowired
private DriverRepository driverRepo;

@GetMapping("/view-drivers")
public List<Driver> getAllDrivers() {
    return driverRepo.findAll();
}



@PostMapping("/add-driver")
public ResponseEntity<String> addDriver(@RequestBody Driver driver) {
    driver.setAvailable(true); // Set availability true by default
    driverRepo.save(driver);
    return ResponseEntity.ok("Driver added successfully");
}



}

