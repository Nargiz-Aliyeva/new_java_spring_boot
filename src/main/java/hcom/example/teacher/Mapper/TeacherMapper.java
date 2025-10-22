package hcom.example.teacher.Mapper;

import hcom.example.teacher.dao.entity.TeacherEntity;
import hcom.example.teacher.dto.TeacherReguestDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TeacherMapper {
    public TeacherEntity entityToDto(TeacherReguestDto e){
        return TeacherEntity.builder().name(e.getName()).surname(e.getSurname()).email(e.getEmail()).build();
    }

    public List<TeacherEntity> dtoToEntitiList(List<TeacherReguestDto> dtos){
        List<TeacherEntity> entities = new ArrayList<>();

        for(TeacherReguestDto d:dtos ){
            var e = entityToDto(d);
            entities.add(e);
        }
        return entities;
    }
//    public List<TeacherReguestDto> entityToLiistDto(List<TeacherEntity>entities){
//        List<TeacherReguestDto> dtos = new ArrayList<>();
//        for(TeacherEntity e:entities){
//            dtos.add(entityToDto(e));
//        }
//        return dtos;
//
//    }
}
