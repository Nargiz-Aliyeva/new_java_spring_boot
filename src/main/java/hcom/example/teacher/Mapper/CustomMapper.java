package hcom.example.teacher.Mapper;

import hcom.example.teacher.dao.entity.CustomEntity;
import hcom.example.teacher.dto.CustomRequestDto;
import hcom.example.teacher.dto.CustomResponDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CustomMapper {
    public CustomEntity requestDtoToEntity(CustomRequestDto requestDto){
        return CustomEntity.builder()
                .fullName(requestDto.getFullName()).surName(requestDto.getSurName()).age(requestDto.getAge()).build();
    }
    public CustomResponDto responsToDto (CustomEntity responsdto){
        return CustomResponDto.builder().fullName(responsdto.getFullName()).surName(responsdto.getSurName()).age(responsdto.getAge()).build();
    }
    public List<CustomResponDto> responDtoList(List<CustomEntity> responsListDto){
        List<CustomResponDto> customers = new ArrayList<>();
        for (CustomEntity entity :responsListDto){
            customers.add(responsToDto(entity));
        }
        return customers;
    }

}
