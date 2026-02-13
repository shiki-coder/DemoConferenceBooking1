package com.example.DemoConferenceBooking1.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RoomDTO {
    private Long id;
    private String name;
    private Integer capacity;
    private String location;
    private List<Long> equipmentIds;

}
