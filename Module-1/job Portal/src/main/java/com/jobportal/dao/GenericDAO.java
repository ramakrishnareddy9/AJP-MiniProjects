package com.jobportal.dao;

import java.util.List;

public interface GenericDAO<T, ID> {
    void save(T entity);

    void update(T entity);

    void delete(ID id, Class<T> clazz);

    T findById(ID id, Class<T> clazz);

    List<T> findAll(Class<T> clazz);
}
