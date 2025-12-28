package com.nhnacademy.exam.hotel.domain;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ViewTypeConverter implements AttributeConverter<ViewType, Integer> {

    @Override
    public Integer convertToDatabaseColumn(ViewType attribute) {
        if (attribute == null) {
            return null;
        }
        return attribute.getDbValue();
    }

    @Override
    public ViewType convertToEntityAttribute(Integer dbData) {
        if (dbData == null) {
            return null;
        }
        return ViewType.fromDbValue(dbData);
    }
}
