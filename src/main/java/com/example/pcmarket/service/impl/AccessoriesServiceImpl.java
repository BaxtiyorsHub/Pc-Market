package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.AccessoriesEntity;
import com.example.pcmarket.payload.AccessoriesDTO;
import com.example.pcmarket.service.AccessoriesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccessoriesServiceImpl implements AccessoriesService {
    @Override
    public AccessoriesEntity create(AccessoriesDTO dto) {
        return null;
    }

    @Override
    public AccessoriesEntity get(String id) {
        return null;
    }

    @Override
    public AccessoriesEntity update(String id, AccessoriesDTO dto) {
        return null;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
