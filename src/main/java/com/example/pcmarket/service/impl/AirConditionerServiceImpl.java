package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.AirConditionerEntity;
import com.example.pcmarket.payload.AirConditionerDTO;
import com.example.pcmarket.service.AirConditionerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AirConditionerServiceImpl implements AirConditionerService {

    @Override
    public AirConditionerEntity create(AirConditionerDTO dto) {
        return null;
    }

    @Override
    public AirConditionerEntity get(String id) {
        return null;
    }

    @Override
    public AirConditionerEntity update(String id, AirConditionerDTO dto) {
        return null;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
