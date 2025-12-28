package com.nhnacademy.exam.hotel.dto;

import com.nhnacademy.exam.hotel.domain.Room;
import com.nhnacademy.exam.hotel.formatter.TimeFormatter;
import lombok.Getter;

@Getter
public class RoomResponse {
    private final Long id;
    private final String name;
    private final Integer capacity;
    private final Integer floor;
    private final Boolean hasBathtub;
    private final String viewType;
    private final Integer offPeakPrice;
    private final Integer peakPrice;


    public RoomResponse(Room room) {
        this.id = room.getId();
        this.name = room.getName();
        this.capacity = room.getCapacity();
        this.floor = room.getFloor();
        this.hasBathtub = room.getHasBathtub();
        this.viewType = room.getViewType().getParameter();
        this.offPeakPrice = room.getOffPeakPrice();
        this.peakPrice = room.getPeakPrice();
    }
}
