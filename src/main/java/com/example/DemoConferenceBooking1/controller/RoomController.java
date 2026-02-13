package com.example.DemoConferenceBooking1.controller;

import com.example.DemoConferenceBooking1.dto.RoomAvailabilityDTO;
import com.example.DemoConferenceBooking1.dto.RoomDTO;
import com.example.DemoConferenceBooking1.entity.Room;
import com.example.DemoConferenceBooking1.service.RoomService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService){
        this.roomService = roomService;
    }

    @PostMapping
    public ResponseEntity<RoomDTO> createRoom(@RequestBody RoomDTO roomDTO){
        Room room = new Room();
        room.setName(roomDTO.getName());
        room.setCapacity(roomDTO.getCapacity());
        room.setLocation(roomDTO.getLocation());

        RoomDTO saved = roomService.createRoom(room, roomDTO.getEquipmentIds());
        return ResponseEntity.ok(saved);
    }

    // To view room availability
    @GetMapping("/availability")
    public ResponseEntity<List<RoomAvailabilityDTO>> getRoomAvailability(){
        return ResponseEntity.ok(roomService.getRoomAvailability());
    }
}

