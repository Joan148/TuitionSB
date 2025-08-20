package com.tuition.joan_rojas.service.impl;

import com.tuition.joan_rojas.exception.ModelNotFoundException;
import com.tuition.joan_rojas.repository.IGenericRepo;
import com.tuition.joan_rojas.service.IGenericService;
import jakarta.persistence.EntityNotFoundException;

import java.lang.reflect.Method;
import java.util.List;


public abstract class GenericServiceImpl<T, ID> implements IGenericService<T,ID> {

    protected abstract IGenericRepo<T, ID> getRepo();

    @Override
    public List<T> findAll() throws Exception {
        return getRepo().findAll();
    }

    @Override
    public T findById(ID id) throws Exception {
        return getRepo().findById(id).orElseThrow(() ->
                new ModelNotFoundException("No se ha encontrado la entidad con ID: " + id)
        );
    }

    @Override
    public T save(T t) throws Exception {
        return getRepo().save(t);
    }

    @Override
    public T update(ID id, T t) throws Exception {

        String name = t.getClass().getSimpleName();
        String methodName= "setId" + name;

        Method setIdClass = t.getClass().getMethod(methodName, id.getClass());
        setIdClass.invoke(t, id);

        getRepo().findById(id).orElseThrow(
                () -> new ModelNotFoundException("No se ha encontrado la entidad con ID: " + id)
        );

        return getRepo().save(t);
    }

    @Override
    public void delete(ID id) throws Exception {
        getRepo().findById(id).orElseThrow(() ->
                        new ModelNotFoundException("No se ha encontrado la entidad con ID: " + id));
        getRepo().deleteById(id);
    }





}
