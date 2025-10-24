

package com.LoginRegister.example.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vpm.controller.UsersController;
import com.vpm.dto.RegisterRequest;
import com.vpm.requests.LoginRequest;
import com.vpm.service.UserService;

@WebMvcTest(UsersController.class)
public class MyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    public void testRegisterUser() throws Exception {
        RegisterRequest request = new RegisterRequest("Sayan", "sayan@gmail.com", "password123", "Customer");

        when(userService.registerUser("Customer", "Sayan", "sayan@gmail.com", "password123"))
                .thenReturn("User Registered");

        mockMvc.perform(post("/register")
                .contentType(MediaType.APPLICATION_JSON) 
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("User Registered"));
    }
    
    
    @Test
    public void testLoginUser() throws Exception {
        LoginRequest request = new LoginRequest("sayan@gmail.com", "password123", "Customer");

        when(userService.loginUser("Customer", "sayan@gmail.com", "password123"))
                .thenReturn("Login Successful");

        mockMvc.perform(post("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("Login Successful"));
    }

}