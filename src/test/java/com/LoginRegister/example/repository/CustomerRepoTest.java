package com.LoginRegister.example.repository;


import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.vpm.entity.Customer;
import com.vpm.repository.CustomerRepo;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerRepoTest {

    @Mock
    private CustomerRepo customerRepo;

    public CustomerRepoTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindByEmail() {
        String email = "test@example.com";
        Customer mockCustomer = new Customer();
        mockCustomer.setEmail(email);

        when(customerRepo.findByEmail(email)).thenReturn(mockCustomer);

        Customer result = customerRepo.findByEmail(email);
        assertNotNull(result);
        assertEquals(email, result.getEmail());
    }

    @Test
    void testExistsByEmail() {
        String email = "exists@example.com";

        when(customerRepo.existsByEmail(email)).thenReturn(true);

        boolean exists = customerRepo.existsByEmail(email);
        assertTrue(exists);
    }
}