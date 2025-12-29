package com.example.projectk.controller;



import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.projectk.model.Users;
import com.example.projectk.repository.UserRepository;
import com.example.projectk.util.JwtUtil;



@RestController
@RequestMapping("/api/auth")  // 🔥 This is important!
@CrossOrigin(origins = "*")
public class AuthController {


    @Autowired
    private UserRepository userRepo;
    @Autowired
    private JwtUtil jwtUtil;


   private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Users user) {
        if (this.userRepo.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }

        user.setPassword(this.passwordEncoder.encode(user.getPassword()));

    
        this.userRepo.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Users request) {
        Optional<Users> userOpt = this.userRepo.findByEmail(request.getEmail());
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email");
        }

        Users user = userOpt.get();
        if (! this.passwordEncoder.matches(request.getPassword(), user.getPassword())) {
    
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
        }
        String token = this.jwtUtil.generateToken(user.getEmail(), user.getRole());



        Map<String, String> response = new HashMap<>();
        response.put("token", token);
        response.put("role", user.getRole());

        return ResponseEntity.ok(response);
    }
}
