package hcom.example.teacher.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CustomRequestDto {
    String fullName;
    String surName;
    Integer age;
}
