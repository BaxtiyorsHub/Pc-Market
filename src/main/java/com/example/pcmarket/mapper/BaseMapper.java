package com.example.pcmarket.mapper;

public interface BaseMapper<D,E> {
    <J> E toEntity(D dto);
    <B> D toDTO(E entity);

    E update(E entity, D dto);

}
