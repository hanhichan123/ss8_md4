package com.ra.service.impl;

import com.ra.dto.response.StudentResponseDTO;
import com.ra.entity.Student;
import com.ra.mapper.StudentMapper;
import com.ra.repository.StudentRepository;
import com.ra.service.StudentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    @Override
    public StudentResponseDTO findById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Not Found"));
        return studentMapper.toStudentResponseDTO(student);
    }
}
