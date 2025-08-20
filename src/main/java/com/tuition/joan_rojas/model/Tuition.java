package com.tuition.joan_rojas.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tuitions")
public class Tuition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idTuition;

    @Column(nullable = false)
    private LocalDateTime tuitionDate;

    @ManyToOne
    @JoinColumn(name = "id_student", nullable = false, foreignKey = @ForeignKey(name = "fk_tuition_student"))
    private Student student;

    @OneToMany(mappedBy = "tuition", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<TuitionDetail> tuitionDetails;

    @Column(nullable = false)
    private boolean enable;
}

