package com.tuition.joan_rojas.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    private Integer idStudent;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, min = 2, message = "El nombre debe tener entre 2 y 50 caracteres")
    private String firstNameStudent;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 50, min = 2, message = "El apellido debe tener entre 2 y 50 caracteres")
    private String lastNameStudent;

    @NotBlank(message = "El DNI es obligatorio")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe tener 8 dígitos")
    private String dni;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 18, message = "La edad mínima es 18 años")
    @Max(value = 80, message = "La edad máxima es 80 años")
    private int age;

}
