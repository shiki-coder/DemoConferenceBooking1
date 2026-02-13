package com.example.DemoConferenceBooking1.service;

import com.example.DemoConferenceBooking1.dto.ApprovalDTO;
import com.example.DemoConferenceBooking1.entity.Approval;
import com.example.DemoConferenceBooking1.entity.Booking;
import com.example.DemoConferenceBooking1.entity.Employee;
import com.example.DemoConferenceBooking1.repository.ApprovalRepository;
import com.example.DemoConferenceBooking1.repository.BookingRepository;
import com.example.DemoConferenceBooking1.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ApprovalService {

    private final ApprovalRepository approvalRepository;
    private final BookingRepository bookingRepository;
    private final EmployeeRepository employeeRepository;

    public ApprovalService(ApprovalRepository approvalRepository,
                           BookingRepository bookingRepository,
                           EmployeeRepository employeeRepository){

        this.approvalRepository = approvalRepository;
        this.bookingRepository = bookingRepository;
        this.employeeRepository = employeeRepository;
    }

    public ApprovalDTO approveBooking(Long bookingId, Long approvedByEmployeeId, boolean approve){

        // Get Booking
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));


        Employee approver = employeeRepository.findById(approvedByEmployeeId)
                .orElseThrow(() -> new RuntimeException("Approver not found"));

        // Update Booking Status
        booking.setStatus(
                approve ? Booking.BookingStatus.APPROVED : Booking.BookingStatus.REJECTED
        );

        // Create Approval
        Approval approval = new Approval();
        approval.setBooking(booking);
        approval.setApprovedBy(approver); // FK set
        approval.setApprovalTime(LocalDateTime.now());
        approval.setRemarks(approve ? "Approved" : "Rejected");

        Approval saved = approvalRepository.save(approval);

        return mapToDTO(saved);
    }

    private ApprovalDTO mapToDTO(Approval approval){
        ApprovalDTO dto = new ApprovalDTO();
        dto.setId(approval.getId());
        dto.setBookingId(approval.getBooking().getId());
        dto.setApprovedByEmployeeId(approval.getApprovedBy().getId()); // FK
        dto.setApprovalTime(approval.getApprovalTime());
        dto.setRemarks(approval.getRemarks());
        return dto;
    }
}

