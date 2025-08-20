package com.tuition.joan_rojas.service;

import com.tuition.joan_rojas.model.Student;
import com.tuition.joan_rojas.repository.IGenericRepo;

import java.util.List;

public interface IStudentService extends IGenericService<Student, Integer> {

    List<Student> findStudentsByAgeDesc();
}
