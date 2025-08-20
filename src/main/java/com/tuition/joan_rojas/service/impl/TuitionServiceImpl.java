package com.tuition.joan_rojas.service.impl;

import com.tuition.joan_rojas.model.Student;
import com.tuition.joan_rojas.model.Tuition;
import com.tuition.joan_rojas.repository.IGenericRepo;
import com.tuition.joan_rojas.repository.ITuitionRepo;
import com.tuition.joan_rojas.service.ITuitionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.AbstractMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TuitionServiceImpl extends GenericServiceImpl<Tuition, Integer> implements ITuitionService {
    private final ITuitionRepo repo;

    @Override
    protected IGenericRepo<Tuition, Integer> getRepo() {
        return repo;
    }

    @Override
    public Map<String, List<String>> getRelationGroupByCourseAndStudent() {

        // 1. Obtener stream de matrículas
        return repo.findAll().stream()

// 2. Convertir cada matrícula en pares (curso, estudiante)
                .flatMap(tuition -> tuition.getTuitionDetails().stream()
                        .map(detail -> {
                            Student s = tuition.getStudent();
                            String c = detail.getCourse().getName();
                            String n = s.getFirstName() + " " + s.getLastName();
                            return new AbstractMap.SimpleEntry<>(c, n);
                        })
                )

// 3. Agrupar por curso (key) y juntar estudiantes (value)
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,           // Agrupa por la clave (curso)
                        Collectors.mapping(
                                Map.Entry::getValue,      // Toma el valor (nombre estudiante)
                                Collectors.toList()       // Junta en una List
                        )
                ));
    }

    /*
    public Map<String, List<String>> getReportGroupByCourseAndStudent() {
        return repo.findAll()
                .stream()
                .collect(Collectors.mapping(t -> t.get))
    }
    */

}
