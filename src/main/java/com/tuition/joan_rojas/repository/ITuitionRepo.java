package com.tuition.joan_rojas.repository;

import com.tuition.joan_rojas.model.Tuition;
import org.springframework.stereotype.Repository;

@Repository
public interface ITuitionRepo extends IGenericRepo<Tuition, Integer> {
}
