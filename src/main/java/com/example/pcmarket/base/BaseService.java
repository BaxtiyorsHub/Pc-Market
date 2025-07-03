package com.example.pcmarket.base;

import org.springframework.stereotype.Service;

@Service
public interface BaseService<D,E> {
    E create(D dto);
    E get(Long id);
    E update(Long id, D dto);
    boolean delete(Long id);
}
