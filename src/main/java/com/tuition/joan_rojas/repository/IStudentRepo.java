package com.tuition.joan_rojas.repository;

import com.tuition.joan_rojas.model.Student;
import org.springframework.stereotype.Repository;

@Repository
public interface IStudentRepo extends IGenericRepo<Student, Integer>{
}
