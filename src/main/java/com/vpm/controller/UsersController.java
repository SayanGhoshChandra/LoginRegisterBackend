package com.vpm.controller;
/*
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.LoginRegister.example.dto.RegisterRequest;
import com.LoginRegister.example.requests.LoginRequest;
import com.LoginRegister.example.service.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class UsersController {

    @Autowired private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        Object user = userService.registerUser(
            request.getRole(),
            request.getName(),
            request.getEmail(),
            request.getPassword()
        );
        return ResponseEntity.ok(user);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Object user = userService.loginUser(
            request.getRole(),
            request.getEmail(),
            request.getPassword()
        );
        return ResponseEntity.ok(user);
    }
    
    @GetMapping ("/hello")
	public String hello() {
		System.out.println("Inside hello() of MyController...");
		return "Hello, you are an authenticated user..";
	}
}
*/



import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@CrossOrigin (origins="http://localhost:4200")


@RestController
@RequestMapping ("/api")

public class UsersController {
	
	@GetMapping ("/hello")
	public String hello() {
		System.out.println("Inside hello() of MyController...");
		return "Hello, you are an authenticated user..";
	}

}
