package com.example.DemoConferenceBooking1.controller;

import com.example.DemoConferenceBooking1.dto.BookingDTO;
import com.example.DemoConferenceBooking1.entity.Booking;
import com.example.DemoConferenceBooking1.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    // Book a room
    @PostMapping
    public ResponseEntity<BookingDTO> createBooking(@RequestBody BookingDTO dto){
        Booking booking = new Booking();
        booking.setStartTime(dto.getStartTime());
        booking.setEndTime(dto.getEndTime());
        booking.setPurpose(dto.getPurpose());
        BookingDTO saved = bookingService.createBooking(booking, dto.getEmployeeId(), dto.getRoomId());
        return ResponseEntity.ok(saved);
    }

    // Cancel booking
    @PutMapping("/{id}/cancel")
    public ResponseEntity<BookingDTO> cancelBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }

    // Get bookings of an employee
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<BookingDTO>> getEmployeeBookings(@PathVariable Long employeeId){
        return ResponseEntity.ok(bookingService.getEmployeeBookings(employeeId));
    }
}

