package hcom.example.teacher.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TeacherReguestDto {
    String name;
    String surname;
    String email;
}
