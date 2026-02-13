package com.example.DemoConferenceBooking1.repository;

import com.example.DemoConferenceBooking1.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
