package com.nhnacademy.exam.hotel.service;

import com.nhnacademy.exam.hotel.controller.UserAuthzValidator;
import com.nhnacademy.exam.hotel.domain.Reservation;
import com.nhnacademy.exam.hotel.domain.Room;
import com.nhnacademy.exam.hotel.dto.ReservationRequest;
import com.nhnacademy.exam.hotel.dto.ReservationResponse;
import com.nhnacademy.exam.hotel.exception.BusinessException;
import com.nhnacademy.exam.hotel.exception.ErrorCode;
import com.nhnacademy.exam.hotel.formatter.TimeFormatter;
import com.nhnacademy.exam.hotel.repository.ReservationRepository;
import com.nhnacademy.exam.hotel.repository.RoomRepository;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;
    private final TimeFormatter timeFormatter;
    private final UserAuthzValidator userAuthzValidator;

    private static final Set<LocalDate> HOLIDAYS = Set.of(
            LocalDate.of(2025, 1, 28),
            LocalDate.of(2025, 1, 29), // 설날
            LocalDate.of(2025, 1, 30),
            LocalDate.of(2025, 8, 15), // 광복절
            LocalDate.of(2025, 10, 5),
            LocalDate.of(2025, 10, 6), // 추석
            LocalDate.of(2025, 10, 7)
    );

    @Transactional
    public Long createReservation(Long hotelId, Long roomId, Long userId, ReservationRequest request) {

        if (!userAuthzValidator.isValid(userId)) {
            throw new BusinessException(ErrorCode.FORBIDDEN_USER);
        }

        Room room = roomRepository.findById(roomId).orElseThrow(() -> new BusinessException(ErrorCode.ROOM_NOT_FOUND));

        if (!room.getHotel().getId().equals(hotelId)) {
            throw new BusinessException(ErrorCode.INVALID_INPUT_VALUE);
        }

        if (!request.getCheckInDate().isBefore(request.getCheckOutDate())) {
            throw new BusinessException(ErrorCode.INVALID_DATE_RANGE);
        }

        if (request.getGuestCount() > room.getCapacity()) {
            throw new BusinessException(ErrorCode.CAPACITY_EXCEEDED);
        }

        if (reservationRepository.existsOverlappingReservation(roomId, request.getCheckInDate(), request.getCheckOutDate())) {
            throw new BusinessException(ErrorCode.RESERVATION_OVERLAP);
        }

        long totalPrice = calculateTotalPrice(room, request.getCheckInDate(), request.getCheckOutDate());

        Reservation reservation = Reservation.builder()
                .room(room)
                .userId(userId)
                .checkInDate(request.getCheckInDate())
                .checkOutDate(request.getCheckOutDate())
                .guestCount(request.getGuestCount())
                .price(totalPrice)
                .build();

        reservationRepository.save(reservation);

        return reservation.getId();
    }

    public List<ReservationResponse> getMyReservations(Long userId) {
        return reservationRepository.findByUserId(userId)
                .stream()
                .map(reservation -> new ReservationResponse(reservation, timeFormatter))
                .collect(Collectors.toList());
    }

    public ReservationResponse getReservation(Long reservationId, Long userId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));

        if (!reservation.getUserId().equals(userId)) {
            throw new BusinessException(ErrorCode.FORBIDDEN_USER);
        }

        return new ReservationResponse(reservation, timeFormatter);
    }

    @Transactional
    public void cancelReservation(Long reservationId, Long userId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESERVATION_NOT_FOUND));

        if (!reservation.getUserId().equals(userId)) {
            throw new BusinessException(ErrorCode.FORBIDDEN_USER);
        }

        reservation.cancel();;
    }

    private long calculateTotalPrice(Room room, LocalDate checkIn, LocalDate checkOut) {
        long totalPrice = 0;
        LocalDate currentDate = checkIn;

        while (currentDate.isBefore(checkOut)) {
            if (isPeakSeason(currentDate)) {
                totalPrice += (room.getPeakPrice() == null) ? 0 : room.getPeakPrice();
            } else {
                totalPrice += (room.getOffPeakPrice() == null) ? 0 : room.getOffPeakPrice();
            }
            currentDate = currentDate.plusDays(1);
        }
        return totalPrice;
    }

    private boolean isPeakSeason(LocalDate date) {
        Month month = date.getMonth();
        if (month == Month.JULY || month == Month.AUGUST) return true;

        DayOfWeek day = date.getDayOfWeek();
        if (day == DayOfWeek.FRIDAY || day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) return true;

        if (HOLIDAYS.contains(date)) return true;

        return false;
    }

}
