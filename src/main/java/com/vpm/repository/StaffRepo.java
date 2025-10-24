package com.vpm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vpm.entity.Staff;

@Repository
public interface StaffRepo extends JpaRepository<Staff, Long> {
    Staff findByEmail(String email);
    boolean existsByEmail(String email);
}