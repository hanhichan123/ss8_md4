package com.ra.controller;

import com.ra.dto.ResponseWrapper;
import com.ra.dto.response.StudentResponseDTO;
import com.ra.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v2/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
       StudentResponseDTO studentResponseDTOList = studentService.findById(id);
       return ResponseEntity.status(200).body(ResponseWrapper.success(studentResponseDTOList,"Lấy về thông tin sinh viên thành công ", HttpStatus.OK.value() ));

    }
}
