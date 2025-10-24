package com.LoginRegister.example.service;


	import static org.junit.jupiter.api.Assertions.*;
	import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
	import org.junit.jupiter.api.Test;
	import org.mockito.InjectMocks;
	import org.mockito.Mock;
	import org.mockito.MockitoAnnotations;

import com.vpm.entity.Admin;
import com.vpm.entity.Customer;
import com.vpm.exception.InvalidCredentialsException;
import com.vpm.exception.UserAlreadyExistsException;
import com.vpm.repository.AdminRepo;
import com.vpm.repository.CustomerRepo;
import com.vpm.repository.StaffRepo;
import com.vpm.service.UserService;

	public class MyServiceTest {

	    @Mock private CustomerRepo customerRepo;
	    @Mock private AdminRepo adminRepo;
	    @Mock private StaffRepo staffRepo;

	    @InjectMocks private UserService userService;

	    @BeforeEach
	    void setUp() {
	        MockitoAnnotations.openMocks(this);
	    }

	    // Register Tests
	    @Test
	    void testRegisterCustomer_Success() {
	        String email = "test@example.com";
	        when(customerRepo.existsByEmail(email)).thenReturn(false);
	        Customer customer = new Customer(null, "Test", email, "pass");
	        when(customerRepo.save(any(Customer.class))).thenReturn(customer);

	        Object result = userService.registerUser("customer", "Test", email, "pass");
	        assertTrue(result instanceof Customer);
	        assertEquals(email, ((Customer) result).getEmail());
	    }

	    @Test
	    void testRegisterCustomer_AlreadyExists() {
	        String email = "test@example.com";
	        when(customerRepo.existsByEmail(email)).thenReturn(true);

	        assertThrows(UserAlreadyExistsException.class, () ->
	            userService.registerUser("customer", "Test", email, "pass"));
	    }

	    // Login Tests
	    @Test
	    void testLoginAdmin_Success() {
	        String email = "admin@example.com";
	        String password = "admin123";
	        Admin admin = new Admin(null, "Admin", email, password);
	        when(adminRepo.findByEmail(email)).thenReturn(admin);

	        Object result = userService.loginUser("admin", email, password);
	        assertTrue(result instanceof Admin);
	        assertEquals(email, ((Admin) result).getEmail());
	    }

	    @Test
	    void testLoginAdmin_InvalidPassword() {
	        String email = "admin@example.com";
	        Admin admin = new Admin(null, "Admin", email, "correctpass");
	        when(adminRepo.findByEmail(email)).thenReturn(admin);

	        assertThrows(InvalidCredentialsException.class, () ->
	            userService.loginUser("admin", email, "wrongpass"));
	    }

	    @Test
	    void testLoginStaff_NotFound() {
	        String email = "staff@example.com";
	        when(staffRepo.findByEmail(email)).thenReturn(null);

	        assertThrows(InvalidCredentialsException.class, () ->
	            userService.loginUser("staff", email, "pass"));
	    }

	    @Test
	    void testRegisterInvalidRole() {
	        assertThrows(RuntimeException.class, () ->
	            userService.registerUser("unknown", "Name", "email@example.com", "pass"));
	    }

	    @Test
	    void testLoginInvalidRole() {
	        assertThrows(RuntimeException.class, () ->
	            userService.loginUser("unknown", "email@example.com", "pass"));
	    }
	}