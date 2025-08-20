package com.tuition.joan_rojas.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tuition_details")
public class TuitionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTuitionDetail;

    @Column(nullable = false)
    private String classroom;

    @ManyToOne
    @JoinColumn(name = "id_course", nullable = false, foreignKey = @ForeignKey(name = "fk_detail_course"))
    private Course course;

    @ManyToOne
    @JsonBackReference
    private Tuition tuition;

}
