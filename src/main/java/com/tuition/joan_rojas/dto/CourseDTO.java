package com.tuition.joan_rojas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO {
    public Integer idCourse;
    public String nameCourse;
    public String initialsCourse;
    private boolean enable;
}
