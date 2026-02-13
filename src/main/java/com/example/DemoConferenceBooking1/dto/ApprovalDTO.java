package com.example.DemoConferenceBooking1.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApprovalDTO {

    private Long id;
    private Long approvedByEmployeeId; // ✔ Only ID needed
    private LocalDateTime approvalTime;
    private String remarks;
    private Long bookingId;

}
