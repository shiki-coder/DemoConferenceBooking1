package com.example.DemoConferenceBooking1.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "approvals")
public class Approval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "approved_by", nullable = false)
    private Employee approvedBy;


    @Column(name = "approval_time")
    private LocalDateTime approvalTime;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @OneToOne
    @JoinColumn(name = "booking_id", nullable = false, unique = true)
    private Booking booking;
}
