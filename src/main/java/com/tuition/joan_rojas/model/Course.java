package com.tuition.joan_rojas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "courses")
public class Course {
    @Id
    @Column(nullable = false, updatable = false, unique = true)
    private Integer idCourse;
    @Column(nullable = false, length = 50, unique = true)
    private String name;
    @Column(nullable = false, length = 8, unique = true)
    private String initials;
    @Column(nullable = false)
    private boolean enable;
}
