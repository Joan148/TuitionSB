package com.tuition.joan_rojas.service;

import com.tuition.joan_rojas.model.Tuition;
import com.tuition.joan_rojas.service.IGenericService;

import java.util.List;
import java.util.Map;

public interface ITuitionService extends IGenericService<Tuition, Integer> {
    Map<String, List<String>> getRelationGroupByCourseAndStudent();
}
