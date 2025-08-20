package com.tuition.joan_rojas.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.tuition.joan_rojas.model.Course;
import com.tuition.joan_rojas.model.Tuition;
import jakarta.persistence.Column;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TuitionDetailDTO {
    private Integer idTuitionDetail;

    @NotNull
    private String classroom;

    @NotNull
    private Course course;

    @NotNull
    @JsonBackReference
    private Tuition tuition;

}
