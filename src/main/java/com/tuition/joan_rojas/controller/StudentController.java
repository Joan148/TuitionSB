package com.tuition.joan_rojas.controller;

import com.tuition.joan_rojas.dto.StudentDTO;
import com.tuition.joan_rojas.model.Student;
import com.tuition.joan_rojas.service.IStudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {
    private final IStudentService service;
    @Qualifier("defaultMapper")
    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getStudents() throws Exception {
        List<StudentDTO> dtoList = service.findAll().stream()
                .map(this::convertToDTO)
                .toList();
        return ResponseEntity.ok().body(dtoList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") Integer id) throws Exception {
        return ResponseEntity.ok().body(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable("id") Integer id, @RequestBody Student student) throws Exception {
        return ResponseEntity.ok().body(service.update(id, student));
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        ResponseEntity.noContent().build();
    }

    /// LAMBDA WITH DB
    @GetMapping("/age")
    public ResponseEntity<List<StudentDTO>> getStudentsByAgeDesc() {
        List<StudentDTO> list = service.findStudentsByAgeDesc().stream()
                .map(this::convertToDTO)
                .toList();
        return ResponseEntity.ok().body(list);
    }

    //DTO

    private StudentDTO convertToDTO(Student obj) {
        return mapper.map(obj, StudentDTO.class);
    }

    private Student convertToEntity(StudentDTO dto){
        return mapper.map(dto, Student.class);
    }

}
