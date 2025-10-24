package com.vpm.dto;

import lombok.Data;

@Data
    public class AuthRequest {
        private String email;
        private String name;
        private String password;
        private String role;
        
        // Getters and setters
    }

