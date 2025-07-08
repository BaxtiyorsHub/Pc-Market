package com.example.pcmarket.base;


public interface BaseMapper<D, E> {
    E toEntity(D dto);

    D toDTO(E entity);

    E update(E entity, D dto);

}
