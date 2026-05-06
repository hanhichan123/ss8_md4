package com.ra.mapper;

import com.ra.dto.response.StudentResponseDTO;
import com.ra.entity.Student;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "Spring")
public interface StudentMapper {
    // CHuyển từ entity => DTO

    StudentResponseDTO toStudentResponseDTO(Student student);
    List<StudentResponseDTO> toStudentResponseDTO(List<Student> students);
    Student toStudent(StudentResponseDTO studentResponseDTO);

}
