package com.example.pcmarket.base.impl;

import com.example.pcmarket.base.BaseService;
import com.example.pcmarket.mapper.BaseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public abstract class BaseServiceImpl<
        R extends JpaRepository<E, String>, // repository
        M extends BaseMapper<D, E>,       // mapper for toEntity, toDTO
        D,                               // DTO
        E                                // Entity
        > implements BaseService<D, E> {

    private R repository;
    private M mapper;

    @Override
    public E create(D dto) {
        E entity = mapper.toEntity(dto);
        return repository.save(entity);
    }

    @Override
    public E get(String id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    public E update(String id, D dto) {
        E entity = get(id);
        E updated = mapper.update(entity, dto);
        return repository.save(updated);
    }

    @Override
    public boolean delete(String id) {
        E e = get(id);
        repository.delete(e);
        return true;
    }
}