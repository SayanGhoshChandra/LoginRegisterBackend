package com.vpm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vpm.entity.Admin;
import com.vpm.entity.Customer;
import com.vpm.entity.Staff;
import com.vpm.exception.InvalidCredentialsException;
import com.vpm.exception.UserAlreadyExistsException;
import com.vpm.repository.AdminRepo;
import com.vpm.repository.CustomerRepo;
import com.vpm.repository.StaffRepo;

@Service
public class UserService {

    @Autowired private CustomerRepo customerRepo;
    @Autowired private AdminRepo adminRepo;
    @Autowired private StaffRepo staffRepo;

    public Object registerUser(String role, String name, String email, String password) {
        switch (role.toLowerCase()) {
            case "customer":
                if (customerRepo.existsByEmail(email)) throw new UserAlreadyExistsException("Customer already exists");
                return customerRepo.save(new Customer(null, name, email, password));
            case "admin":
                if (adminRepo.existsByEmail(email)) throw new UserAlreadyExistsException("Admin already exists");
                return adminRepo.save(new Admin(null, name, email, password));
            case "staff":
                if (staffRepo.existsByEmail(email)) throw new UserAlreadyExistsException("Staff already exists");
                return staffRepo.save(new Staff(null, name, email, password));
            default:
                throw new RuntimeException("Invalid role");
        }
    }

    public Object loginUser(String role, String email, String password) {
        switch (role.toLowerCase()) {
            case "customer":
                Customer customer = customerRepo.findByEmail(email);
                if (customer == null || !customer.getPassword().equals(password)) throw new InvalidCredentialsException("Invalid credentials");
                return customer;
            case "admin":
                Admin admin = adminRepo.findByEmail(email);
                if (admin == null || !admin.getPassword().equals(password)) throw new InvalidCredentialsException("Invalid credentials");
                return admin;
            case "staff":
                Staff staff = staffRepo.findByEmail(email);
                if (staff == null || !staff.getPassword().equals(password)) throw new InvalidCredentialsException("Invalid credentials");
                return staff;
            default:
                throw new RuntimeException("Invalid role");
        }
    }
}