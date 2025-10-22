package hcom.example.teacher.services;

import hcom.example.teacher.Mapper.TeacherMapper;
import hcom.example.teacher.dao.repository.TeacherRepository;
import hcom.example.teacher.dto.TeacherReguestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public void saveTeachers(List<TeacherReguestDto> dtos){
        var teachersEntities = teacherMapper.dtoToEntitiList(dtos);
        teacherRepository.saveAll(teachersEntities);
    }
}
