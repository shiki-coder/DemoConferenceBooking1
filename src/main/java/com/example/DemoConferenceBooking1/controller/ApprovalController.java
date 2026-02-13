package com.example.DemoConferenceBooking1.controller;

import com.example.DemoConferenceBooking1.dto.ApprovalDTO;
import com.example.DemoConferenceBooking1.service.ApprovalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/approvals")
public class ApprovalController {

    private final ApprovalService approvalService;

    public ApprovalController(ApprovalService approvalService){
        this.approvalService = approvalService;
    }

    @PostMapping("/{bookingId}")
    public ResponseEntity<ApprovalDTO> approveBooking(
            @PathVariable Long bookingId,
            @RequestParam Long approvedByEmployeeId,
            @RequestParam boolean approve) {

        ApprovalDTO dto = approvalService.approveBooking(
                bookingId,
                approvedByEmployeeId,
                approve
        );

        return ResponseEntity.ok(dto);
    }
}


