package hcom.example.teacher.controller;

import hcom.example.teacher.dto.TeacherReguestDto;
import hcom.example.teacher.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/Teacher")
public class TeacherController {
    private final TeacherService teacherService;


    @PostMapping("/add")
    public void teacherCreate(@RequestBody List<TeacherReguestDto> dto){
teacherService.saveTeachers(dto);
    }

}
//pagination