package com.vpm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.vpm.config.JwtUtils;
import com.vpm.dto.AuthRequest;
import com.vpm.dto.AuthResponse;
import com.vpm.entity.Admin;
import com.vpm.entity.Customer;
import com.vpm.entity.Staff;
import com.vpm.repository.AdminRepo;
import com.vpm.repository.CustomerRepo;
import com.vpm.repository.StaffRepo;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private AdminRepo adminRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private StaffRepo staffRepo;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        Authentication authentication = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        String token = jwtUtils.generateToken(request.getEmail());
        String role = null;
        String email = request.getEmail();

        if (adminRepo.findByEmail(email) != null) {
            role = "Admin";
        } else if (staffRepo.findByEmail(email) != null) {
            role = "Staff";
        } else if (customerRepo.findByEmail(email) != null) {
            role = "Customer";
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new AuthResponse(null, "Unknown"));
        }

        return ResponseEntity.ok(new AuthResponse(token, role));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request) {
        String role = request.getRole().toLowerCase();
        String email = request.getEmail();
        String name = request.getName();
        String password = request.getPassword();

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPassword = encoder.encode(password);

        switch (role) {
            case "admin":
                if (adminRepo.findByEmail(email) != null) {
                    return ResponseEntity.badRequest().body("Admin already exists");
                }
                adminRepo.save(new Admin(null, name, email, encodedPassword));
                break;
            case "customer":
                if (customerRepo.findByEmail(email) != null) {
                    return ResponseEntity.badRequest().body("Customer already exists");
                }
                customerRepo.save(new Customer(null, name, email, encodedPassword));
                break;
            case "staff":
                if (staffRepo.findByEmail(email) != null) {
                    return ResponseEntity.badRequest().body("Staff already exists");
                }
                staffRepo.save(new Staff(null, name, email, encodedPassword));
                break;
            default:
                return ResponseEntity.badRequest().body("Invalid role");
        }

        return ResponseEntity.ok("User registered successfully");
    }
}