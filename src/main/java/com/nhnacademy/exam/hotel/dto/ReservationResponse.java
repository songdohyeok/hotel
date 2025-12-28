package com.nhnacademy.exam.hotel.dto;

import com.nhnacademy.exam.hotel.domain.Reservation;
import com.nhnacademy.exam.hotel.formatter.TimeFormatter;
import lombok.Getter;

@Getter
public class ReservationResponse {
    private final Long id;
    private final Long userId;
    private final Long roomId;
    private final String roomName;
    private final Integer floor;
    private final String checkInDate;
    private final String checkOutDate;
    private final Integer guestCount;
    private final String status;
    private final String createdAt;
    private final Long price;

    public ReservationResponse(Reservation reservation, TimeFormatter timeFormatter) {
        this.id = reservation.getId();
        this.userId = reservation.getUserId();
        this.roomId = reservation.getRoom().getId();
        this.roomName = reservation.getRoom().getName();
        this.floor = reservation.getRoom().getFloor();
        this.checkInDate = reservation.getCheckInDate().toString();
        this.checkOutDate = reservation.getCheckOutDate().toString();
        this.guestCount = reservation.getGuestCount();
        this.status = reservation.getStatus().name();
        this.createdAt = timeFormatter.convert(reservation.getCreatedAt());
        this.price = reservation.getPrice();
    }
}
