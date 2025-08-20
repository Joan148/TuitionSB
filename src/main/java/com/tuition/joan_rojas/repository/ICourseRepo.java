package com.tuition.joan_rojas.repository;

import com.tuition.joan_rojas.model.Course;
import org.springframework.stereotype.Repository;

@Repository
public interface ICourseRepo extends IGenericRepo<Course, Integer> {
}
