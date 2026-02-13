package com.example.DemoConferenceBooking1.repository;


import com.example.DemoConferenceBooking1.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByEmployeeId(Long employeeId);

    List<Booking> findByRoomId(Long roomId);
}
