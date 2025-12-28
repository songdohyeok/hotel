package com.nhnacademy.exam.hotel.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class RoomRequest {
    private String name;
    private Integer capacity;
    private Integer floor;
    private Boolean hasBathtub;
    private String viewType;
}
