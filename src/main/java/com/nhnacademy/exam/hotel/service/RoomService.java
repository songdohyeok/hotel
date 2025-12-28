package com.nhnacademy.exam.hotel.service;

import com.nhnacademy.exam.hotel.domain.Hotel;
import com.nhnacademy.exam.hotel.domain.Room;
import com.nhnacademy.exam.hotel.domain.ViewType;
import com.nhnacademy.exam.hotel.dto.RoomRequest;
import com.nhnacademy.exam.hotel.dto.RoomResponse;
import com.nhnacademy.exam.hotel.exception.BusinessException;
import com.nhnacademy.exam.hotel.exception.ErrorCode;
import com.nhnacademy.exam.hotel.formatter.TimeFormatter;
import com.nhnacademy.exam.hotel.repository.HotelRepository;
import com.nhnacademy.exam.hotel.repository.RoomRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RoomService {
    // RoomResponse 클래스는 Room Entity 객체를 클라이언트에게 응답하기 위한 DTO 입니다.
    // 객실 정보 조회 API 명세서의 Response 양식을 보시고 적절한 형태로 RoomResponse 클래스를 만들어주세요.
    // JSON message 의 viewType 속성은 미리 제공한 ViewType enum의 parameter 값을 사용해야 합니다.
    // Hint. javax.persistence.AttributeConverter 인터페이스와 @Convert 애너테이션을 사용하면 됩니다.
    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;

    public List<RoomResponse> getRoomsByHotelId(Long hotelId) {
        if (!hotelRepository.existsById(hotelId)) {
            throw new BusinessException(ErrorCode.HOTEL_NOT_FOUND);
        }

        return roomRepository.findByHotelId(hotelId).stream()
                .map(RoomResponse::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public Long createRoom(Long hotelId, RoomRequest request) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new BusinessException(ErrorCode.HOTEL_NOT_FOUND));

        if (roomRepository.existsByHotelIdAndName(hotelId, request.getName())) {
            throw new BusinessException(ErrorCode.ROOM_NAME_DUPLICATED);
        }

        Room room = Room.builder()
                .hotel(hotel)
                .name(request.getName())
                .capacity(request.getCapacity())
                .floor(request.getFloor())
                .hasBathtub(request.getHasBathtub())
                .viewType(ViewType.fromParameter(request.getViewType()))
                .build();

        roomRepository.save(room);

        return room.getId();
    }
}
