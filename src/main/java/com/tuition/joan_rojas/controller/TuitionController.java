package com.tuition.joan_rojas.controller;

import com.tuition.joan_rojas.dto.TuitionDTO;
import com.tuition.joan_rojas.model.Tuition;
import com.tuition.joan_rojas.service.ITuitionService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tuition")
@RequiredArgsConstructor
public class TuitionController {
    private final ITuitionService service;

    private final ModelMapper mapper;

    @GetMapping
    public ResponseEntity<List<Tuition>> getTuitions() throws Exception {
        return ResponseEntity.ok().body(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tuition> getTuitionById(@PathVariable("id") Integer id) throws Exception {
        return ResponseEntity.ok().body(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Tuition> saveTuition(@RequestBody Tuition tuition) throws Exception {
        if (tuition.getTuitionDate() == null) {
            tuition.setTuitionDate(LocalDateTime.now());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(tuition));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tuition> updateTuition(@PathVariable("id") Integer id, @RequestBody Tuition tuition) throws Exception {
        return ResponseEntity.ok().body(service.update(id, tuition));
    }

    @DeleteMapping("/{id}")
    public void deleteTuition(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        ResponseEntity.noContent().build();
    }

    @GetMapping("/report/course/student")
    public ResponseEntity<Map<String, List<String>>> getReportCourseStudent() {
        return ResponseEntity.ok().body(service.getRelationGroupByCourseAndStudent());
    }

    /// DTO
    
    private TuitionDTO convertToDTO(Tuition obj) {
        return mapper.map(obj, TuitionDTO.class);
    }

    private Tuition convertToEntity(TuitionDTO dto){
        return mapper.map(dto, Tuition.class);
    }


}
