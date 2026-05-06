package com.ra.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class StudentRequestDTO {
    @NotBlank(message = "Tên sinh viên không được để trống !")
    private String name;

}
