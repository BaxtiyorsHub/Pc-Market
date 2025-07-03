package com.example.pcmarket.mapper;


public interface BaseMapper<D, E> {
    E toEntity(D dto);

    D toDTO(E entity);

    E update(E entity, D dto);

}
