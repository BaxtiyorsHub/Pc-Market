package com.example.pcmarket.base.impl;

import com.example.pcmarket.base.BaseService;
import com.example.pcmarket.base.BaseMapper;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

public abstract class BaseServiceImpl<
        R extends JpaRepository<E, String>, // repository
        M extends BaseMapper<D, E>,         // mapper for toEntity, toDTO
        D,                                  // DTO
        E                                   // Entity
        > implements BaseService<D, E> {

    private final R repository;
    private final M mapper;

    public BaseServiceImpl(R repository, M mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    @Override
    public D create(D dto) {
        return mapper.toDTO(
                repository.save(mapper.toEntity(dto)));
    }

    @Override
    public E getEntity(String id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    public D getDTO(String id) {
        return mapper.toDTO(getEntity(id));
    }

    @Transactional
    @Override
    public D update(String id, D dto) {
        return mapper.toDTO(
                repository.save(
                        mapper.update(getEntity(id), dto)));
    }

    @Override
    @Transactional
    public boolean delete(String id) {
        E e = getEntity(id);
        repository.delete(e);
        return true;
    }
}