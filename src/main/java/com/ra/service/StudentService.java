package com.ra.service;

import com.ra.dto.response.StudentResponseDTO;

public interface StudentService {
    StudentResponseDTO findById(Long id);
}
