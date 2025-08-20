package com.tuition.joan_rojas.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.tuition.joan_rojas.model.Student;
import com.tuition.joan_rojas.model.TuitionDetail;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TuitionDTO {
    private Integer idTuition;

    @NotNull
    private LocalDateTime tuitionDate;

    @NotNull
    private Student student;

    @NotNull
    @JsonManagedReference
    private List<TuitionDetail> tuitionDetails;

    @NotNull
    private boolean enable;

}
