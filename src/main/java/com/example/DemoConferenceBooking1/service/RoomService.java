package com.example.DemoConferenceBooking1.service;

import com.example.DemoConferenceBooking1.dto.RoomAvailabilityDTO;
import com.example.DemoConferenceBooking1.dto.RoomDTO;
import com.example.DemoConferenceBooking1.entity.Booking;
import com.example.DemoConferenceBooking1.entity.Equipment;
import com.example.DemoConferenceBooking1.entity.Room;
import com.example.DemoConferenceBooking1.repository.BookingRepository;
import com.example.DemoConferenceBooking1.repository.EquipmentRepository;
import com.example.DemoConferenceBooking1.repository.RoomRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final EquipmentRepository equipmentRepository;
    private final BookingRepository bookingRepository;

    public RoomService(RoomRepository roomRepository,
                       EquipmentRepository equipmentRepository,
                       BookingRepository bookingRepository){
        this.roomRepository = roomRepository;
        this.equipmentRepository = equipmentRepository;
        this.bookingRepository = bookingRepository;
    }

    public RoomDTO createRoom(Room room, List<Long> equipmentIds){
        List<Equipment> equipmentList = equipmentRepository.findAllById(equipmentIds);
        room.setEquipmentList(equipmentList);
        Room saved = roomRepository.save(room);
        RoomDTO dto = new RoomDTO();
        dto.setId(saved.getId());
        dto.setName(saved.getName());
        dto.setCapacity(saved.getCapacity());
        dto.setLocation(saved.getLocation());
        dto.setEquipmentIds(equipmentList.stream().map(Equipment::getId).toList());
        return dto;
    }

    public List<RoomAvailabilityDTO> getRoomAvailability() {
        List<Room> rooms = roomRepository.findAll();
        return rooms.stream().map(room -> {
            RoomAvailabilityDTO dto = new RoomAvailabilityDTO();
            dto.setRoomId(room.getId());
            dto.setRoomName(room.getName());

            List<Booking> bookings = room.getBookings();

            dto.setAvailable(bookings.isEmpty());
            return dto;
        }).collect(Collectors.toList());
    }
}
