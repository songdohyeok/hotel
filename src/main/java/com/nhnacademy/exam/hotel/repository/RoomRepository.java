package com.nhnacademy.exam.hotel.repository;

import com.nhnacademy.exam.hotel.domain.Room;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelId(Long hotelId);
    boolean existsByHotelIdAndName(Long hotelId, String name);

    @Query("SELECT r FROM Room r " +
            "WHERE r.hotel.id = :hotelId " +
            "AND r.capacity >= :guestCount " +
            "AND r.id NOT IN (" +
            "   SELECT res.room.id FROM Reservation res " +
            "   WHERE res.status <> 'CANCELLED' " +
            "   AND (res.checkInDate < :checkOutDate AND res.checkOutDate > :checkInDate)" +
            ")")
    Page<Room> findAvailableRooms(
            @Param("hotelId") Long hotelId,
            @Param("guestCount") Integer guestCount,
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate,
            Pageable pageable
    );
}
