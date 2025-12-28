package com.nhnacademy.exam.hotel.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "유효하지 않은 입력값입니다."),
    ROOM_NAME_DUPLICATED(HttpStatus.BAD_REQUEST, "이미 존재하는 객실 이름입니다."),
    INVALID_DATE_RANGE(HttpStatus.BAD_REQUEST, "체크아웃 날짜는 체크인 날짜보다 이후여야 합니다."),
    CAPACITY_EXCEEDED(HttpStatus.BAD_REQUEST, "객실 수용 인원을 초과했습니다."),
    RESERVATION_OVERLAP(HttpStatus.BAD_REQUEST, "선택하신 날짜에 이미 예약이 존재합니다."),

    FORBIDDEN_USER(HttpStatus.FORBIDDEN, "권한이 없는 사용자입니다."),

    HOTEL_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 호텔입니다."),
    ROOM_NOT_FOUND(HttpStatus.NOT_FOUND, "존재하지 않는 객실입니다."),
    RESERVATION_NOT_FOUND(HttpStatus.NOT_FOUND, "예약을 찾을 수 없습니다."),

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "시스템에서 에러가 발생했습니다.");

    private final HttpStatus status;
    private final String message;
}
