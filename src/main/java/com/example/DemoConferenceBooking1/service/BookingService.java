package com.example.DemoConferenceBooking1.service;


import com.example.DemoConferenceBooking1.dto.BookingDTO;
import com.example.DemoConferenceBooking1.entity.Booking;
import com.example.DemoConferenceBooking1.entity.Employee;
import com.example.DemoConferenceBooking1.entity.Room;
import com.example.DemoConferenceBooking1.repository.BookingRepository;
import com.example.DemoConferenceBooking1.repository.EmployeeRepository;
import com.example.DemoConferenceBooking1.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final EmployeeRepository employeeRepository;
    private final RoomRepository roomRepository;

    public BookingService(BookingRepository bookingRepository,
                          EmployeeRepository employeeRepository,
                          RoomRepository roomRepository){
        this.bookingRepository = bookingRepository;
        this.employeeRepository = employeeRepository;
        this.roomRepository = roomRepository;
    }

    // Book a room
    public BookingDTO createBooking(Booking booking, Long employeeId, Long roomId){
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        booking.setEmployee(employee);
        booking.setRoom(room);
        booking.setStatus(Booking.BookingStatus.PENDING);

        Booking saved = bookingRepository.save(booking);
        return mapToDTO(saved);
    }

    // Cancel a booking
    public BookingDTO cancelBooking(Long bookingId){
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        Booking saved = bookingRepository.save(booking);
        return mapToDTO(saved);
    }

    // Get bookings for an employee
    public List<BookingDTO> getEmployeeBookings(Long employeeId){
        List<Booking> bookings = bookingRepository.findByEmployeeId(employeeId);
        return bookings.stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    // Map entity to DTO
    private BookingDTO mapToDTO(Booking booking){
        BookingDTO dto = new BookingDTO();
        dto.setId(booking.getId());
        dto.setStartTime(booking.getStartTime());
        dto.setEndTime(booking.getEndTime());
        dto.setPurpose(booking.getPurpose());
        dto.setStatus(booking.getStatus().name());
        dto.setEmployeeId(booking.getEmployee().getId());
        dto.setRoomId(booking.getRoom().getId());
        return dto;
    }
}

