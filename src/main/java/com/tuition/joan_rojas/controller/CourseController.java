package com.tuition.joan_rojas.controller;

import com.tuition.joan_rojas.model.Course;
import com.tuition.joan_rojas.service.ICourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
@RequiredArgsConstructor
public class CourseController {
    private final ICourseService service;

    @GetMapping
    public ResponseEntity<List<Course>> getCourses() throws Exception {
        return ResponseEntity.ok().body(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable("id") Integer id) throws Exception {
        return ResponseEntity.ok().body(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Course> saveCourse(@RequestBody Course course) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(course));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable("id") Integer id, @RequestBody Course course) throws Exception {
        return ResponseEntity.ok().body(service.update(id, course));
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        ResponseEntity.noContent().build();
    }
}
