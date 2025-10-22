package hcom.example.teacher.controller;

import hcom.example.teacher.dto.CustomRequestDto;
import hcom.example.teacher.dto.CustomResponDto;
import hcom.example.teacher.dto.CustomerFilterDto;
import hcom.example.teacher.services.CustomService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor


public class CustomerController {
    private final CustomService customService;
    @PostMapping("/add")
    public  Long addCustomer(@RequestBody CustomRequestDto requestDto){
        return customService.addCustomer(requestDto);
    }
    @GetMapping("/get")
    public ResponseEntity< Page<CustomResponDto>> getUser(CustomerFilterDto filterDto){
        Page<CustomResponDto> customers = customService.getCustomer(filterDto);
        return customers.isEmpty()?ResponseEntity.noContent().build():ResponseEntity.ok(customers);
    }
}
