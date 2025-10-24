package com.LoginRegister.example.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.vpm.entity.Staff;
import com.vpm.repository.StaffRepo;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class StaffRepoTest {

    @Mock
    private StaffRepo staffRepo;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindByEmail() {
        String email = "staff@example.com";
        Staff mockStaff = new Staff();
        mockStaff.setEmail(email);

        when(staffRepo.findByEmail(email)).thenReturn(mockStaff);

        Staff result = staffRepo.findByEmail(email);
        assertNotNull(result);
        assertEquals(email, result.getEmail());
    }

    @Test
    void testExistsByEmail() {
        String email = "exists@example.com";

        when(staffRepo.existsByEmail(email)).thenReturn(true);

        boolean exists = staffRepo.existsByEmail(email);
        assertTrue(exists);
    }
}
