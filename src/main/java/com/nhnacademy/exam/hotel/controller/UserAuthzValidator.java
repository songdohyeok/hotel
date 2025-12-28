package com.nhnacademy.exam.hotel.controller;

import java.util.Objects;
import org.springframework.stereotype.Component;

@Component
public class UserAuthzValidator {
    private static final Long VALID_USER_ID = 100L;

    public static Boolean isValid(Long userId) {
        if (Objects.isNull(userId))
            return false;

        return VALID_USER_ID.longValue() == userId.longValue();
    }

}
