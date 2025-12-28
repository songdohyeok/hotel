package com.nhnacademy.exam.hotel.controller;


import com.nhnacademy.exam.hotel.domain.Room;
import com.nhnacademy.exam.hotel.dto.RoomRequest;
import com.nhnacademy.exam.hotel.dto.RoomResponse;
import com.nhnacademy.exam.hotel.formatter.TimeFormatter;
import com.nhnacademy.exam.hotel.repository.RoomRepository;
import com.nhnacademy.exam.hotel.service.RoomService;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/hotel-api")
public class RoomController {

    private final RoomRepository roomRepository;
    private final RoomService roomService;

    @GetMapping("/hotels/{hotelId}/rooms")
    public ResponseEntity<List<RoomResponse>> getRooms(
            @PathVariable Long hotelId) {

        List<RoomResponse> rooms = roomService.getRoomsByHotelId(hotelId);
        return ResponseEntity.ok(rooms);
    }

    @PostMapping("/hotels/{hotelId}/rooms")
    public ResponseEntity<Map<String, String>> createRoom(
            @PathVariable Long hotelId,
            @RequestBody RoomRequest request) {

        Long roomId = roomService.createRoom(hotelId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Collections.singletonMap("id", String.valueOf(roomId)));
    }

    @GetMapping("/rooms")
    public ResponseEntity<Page<RoomResponse>> searchRooms(
            @RequestParam Long hotelId,
            @RequestParam Integer guestCount,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate checkInDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate checkOutDate,
            @PageableDefault Pageable pageable
    ) {
        Page<Room> roomPage = roomRepository.findAvailableRooms(hotelId, guestCount, checkInDate, checkOutDate, pageable);

        Page<RoomResponse> response = roomPage.map(RoomResponse::new);

        return ResponseEntity.ok(response);
    }
}