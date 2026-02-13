package com.example.DemoConferenceBooking1.repository;

import com.example.DemoConferenceBooking1.entity.Approval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApprovalRepository extends JpaRepository<Approval, Long> {

    Approval findByBookingId(Long bookingId);
}
