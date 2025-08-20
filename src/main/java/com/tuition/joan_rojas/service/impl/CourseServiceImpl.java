package com.tuition.joan_rojas.service.impl;

import com.tuition.joan_rojas.model.Course;
import com.tuition.joan_rojas.repository.ICourseRepo;
import com.tuition.joan_rojas.repository.IGenericRepo;
import com.tuition.joan_rojas.service.ICourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends GenericServiceImpl<Course, Integer> implements ICourseService {
    private final ICourseRepo repo;

    @Override
    protected IGenericRepo getRepo() {
        return repo;
    }
}
