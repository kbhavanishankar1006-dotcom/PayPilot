package com.paypilot.entity;
 
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
 
@Converter(autoApply = true)
public class BooleanToYNConverter implements AttributeConverter<Boolean, String> {
 
    @Override
    public String convertToDatabaseColumn(Boolean value) {
        if (value != null && value) {
            return "Y";
        } else {
            return "N";
        }
    }
 
    @Override
    public Boolean convertToEntityAttribute(String dbData) {
        if ("Y".equalsIgnoreCase(dbData)) {
            return true;
        } else {
            return false;
        }
    }
}