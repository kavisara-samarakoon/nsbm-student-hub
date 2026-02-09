package com.nsbm.studenthub.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentRequest {
    @NotBlank private String name;
    @NotBlank @Email private String email;
    @NotBlank private String batch;
    @NotNull @DecimalMin("0.0") @DecimalMax("4.0") private Double gpa;
}
