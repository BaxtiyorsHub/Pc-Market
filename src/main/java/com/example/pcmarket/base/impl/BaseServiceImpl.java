package com.example.pcmarket.base.impl;

import com.example.pcmarket.exp.AppBadException;
import com.example.pcmarket.base.BaseService;
import com.example.pcmarket.mapper.BaseMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;

@RequiredArgsConstructor
public abstract class BaseServiceImpl<
        R extends JpaRepository<E,Long>, // repository
        M extends BaseMapper<D,E>,       // mapper for toEntity, toDTO
        D,                               // DTO
        E                                // Entity
        > implements BaseService<D,E> {

    protected final R repository;
    protected final M mapper;

    @Override
    public E create(D dto) {
        E entity = mapper.toEntity(dto);
        return repository.save(entity);
    }

    @Override
    public E get(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new AppBadException("Bunday " + id + " li entity mavjud emas!"));
    }

    @Override
    public E update(Long id, D dto) {
        E entity = get(id);
        E updated = mapper.update(entity, dto);
        return repository.save(updated);
    }

    @Override
    public boolean delete(Long id) {
        E e = get(id);
        repository.delete(e);
        return true;
    }
}