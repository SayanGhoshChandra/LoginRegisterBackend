package com.LoginRegister.example.repository;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.vpm.entity.Admin;
import com.vpm.repository.AdminRepo;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class AdminRepoTest {

    @Mock
    private AdminRepo adminRepo;

    public AdminRepoTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testFindByEmail() {
        String email = "admin@example.com";
        Admin mockAdmin = new Admin();
        mockAdmin.setEmail(email);

        when(adminRepo.findByEmail(email)).thenReturn(mockAdmin);

        Admin found = adminRepo.findByEmail(email);
        assertNotNull(found);
        assertEquals(email, found.getEmail());
    }

    @Test
    void testExistsByEmail() {
        String email = "admin@example.com";

        when(adminRepo.existsByEmail(email)).thenReturn(true);

        boolean exists = adminRepo.existsByEmail(email);
        assertTrue(exists);
    }
}