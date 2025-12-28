package com.nhnacademy.exam.hotel.controller;

import com.nhnacademy.exam.hotel.dto.ReservationRequest;
import com.nhnacademy.exam.hotel.dto.ReservationResponse;
import com.nhnacademy.exam.hotel.service.ReservationService;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/hotel-api")
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping("/hotels/{hotelId}/rooms/{roomId}/reservations")
    public ResponseEntity<Map<String, String>> createReservation(
            @PathVariable Long hotelId,
            @PathVariable Long roomId,
            @RequestBody ReservationRequest request,
            @AuthenticationPrincipal Long userId
    ) {
        log.info("예약 요청 - Room: {}, User: {}", roomId, userId);
        Long reservationId = reservationService.createReservation(hotelId, roomId, userId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Collections.singletonMap("id", String.valueOf(reservationId)));
    }

    @GetMapping("/reservations/me")
    public ResponseEntity<List<ReservationResponse>> getMyReservations(
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(reservationService.getMyReservations(userId));
    }

    @GetMapping("/reservations/{reservationId}")
    public ResponseEntity<ReservationResponse> getReservation(
            @PathVariable Long reservationId,
            @AuthenticationPrincipal Long userId
    ) {
        ReservationResponse response = reservationService.getReservation(reservationId, userId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/reservations/{reservationId}")
    public ResponseEntity<Void> cancelReservation(
            @PathVariable Long reservationId,
            @AuthenticationPrincipal Long userId
    ) {
        reservationService.cancelReservation(reservationId, userId);
        return ResponseEntity.noContent().build();
    }
}