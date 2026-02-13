package com.example.DemoConferenceBooking1.repository;

import com.example.DemoConferenceBooking1.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}
