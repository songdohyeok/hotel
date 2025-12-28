package com.nhnacademy.exam.hotel.formatter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DefaultTimeFormatter implements TimeFormatter{
    private final String pattern;

    public DefaultTimeFormatter(@Value("${time.format.pattern}") String pattern) {
        this.pattern = pattern;
    }

    @Override
    public String convert(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return localDateTime.format(DateTimeFormatter.ofPattern(pattern));
    }
}
