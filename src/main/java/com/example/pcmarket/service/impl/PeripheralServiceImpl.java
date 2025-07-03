package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.PeripheralEntity;
import com.example.pcmarket.payload.PeripheralDTO;
import com.example.pcmarket.service.PeripheralService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PeripheralServiceImpl implements PeripheralService {
    @Override
    public PeripheralEntity create(PeripheralDTO dto) {
        return null;
    }

    @Override
    public PeripheralEntity get(String id) {
        return null;
    }

    @Override
    public PeripheralEntity update(String id, PeripheralDTO dto) {
        return null;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
