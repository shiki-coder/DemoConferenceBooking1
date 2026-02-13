package com.example.DemoConferenceBooking1.repository;

import com.example.DemoConferenceBooking1.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}
