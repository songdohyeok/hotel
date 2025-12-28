package com.nhnacademy.exam.hotel.repository;

import com.nhnacademy.exam.hotel.domain.Reservation;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    // 내 예약 조회 (체크인 날짜 내림차순 정렬)
    @Query("SELECT r FROM Reservation r JOIN FETCH r.room WHERE r.userId = :userId ORDER BY r.checkInDate DESC")
    List<Reservation> findByUserId(@Param("userId") Long userId);

    // 중복 예약 확인 (기존 예약이 활성 상태 + 날짜가 겹치는지)
    @Query("SELECT COUNT(r) > 0 " +
            "FROM Reservation r " +
            "WHERE r.room.id = :roomId " +
            "AND r.status <> 'CANCELLED' " +
            "AND (r.checkInDate < :checkOutDate AND r.checkOutDate > :checkInDate)")
    boolean existsOverlappingReservation(@Param("roomId") Long roomId,
                                         @Param("checkInDate") LocalDate checkInDate,
                                         @Param("checkOutDate") LocalDate checkOutDate);
}
