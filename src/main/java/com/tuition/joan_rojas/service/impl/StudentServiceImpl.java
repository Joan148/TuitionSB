package com.tuition.joan_rojas.service.impl;

import com.tuition.joan_rojas.model.Student;
import com.tuition.joan_rojas.repository.IGenericRepo;
import com.tuition.joan_rojas.repository.IStudentRepo;
import com.tuition.joan_rojas.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl extends GenericServiceImpl<Student, Integer> implements IStudentService {

    private final IStudentRepo repo;

    @Override
    protected IGenericRepo getRepo() {
        return repo;
    }

    @Override
    public List<Student> findStudentsByAgeDesc() {
        return repo.findAll().stream()
                .sorted(Comparator.comparing(Student::getAge).reversed())
                .toList();
    }
}
