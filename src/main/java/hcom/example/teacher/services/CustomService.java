package hcom.example.teacher.services;

import hcom.example.teacher.Mapper.CustomMapper;
import hcom.example.teacher.dao.entity.CustomEntity;
import hcom.example.teacher.dao.repository.CustomerRepo;
import hcom.example.teacher.dto.CustomRequestDto;
import hcom.example.teacher.dto.CustomResponDto;
import hcom.example.teacher.dto.CustomerFilterDto;
import hcom.example.teacher.specification.CustomSpecification;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomService {
    private final CustomerRepo customerRepo;
    private  final CustomMapper customMapper;
    public  Long addCustomer(CustomRequestDto requestDto){
        var savedCustomer = customerRepo.save(customMapper.requestDtoToEntity(requestDto));
        return savedCustomer.getId();
    }
    public Page<CustomResponDto> getCustomer(CustomerFilterDto filterDto){
        Pageable pageable = PageRequest.of(filterDto.getPage() , filterDto.getSize());
        Specification<CustomEntity>spec = Specification.allOf(
                CustomSpecification.hasName(filterDto.getName()),
                CustomSpecification.hassurName(filterDto.getSurName()),
                CustomSpecification.hasAge(filterDto.getAge())
        );
        Page<CustomEntity>customers = customerRepo.findAll(spec , pageable);
        return customers.map(customMapper::responsToDto);
    }

}
