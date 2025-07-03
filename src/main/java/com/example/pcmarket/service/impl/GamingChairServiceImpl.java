package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.GamingChairEntity;
import com.example.pcmarket.payload.GamingChairDTO;
import com.example.pcmarket.service.GamingChairsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class GamingChairServiceImpl implements GamingChairsService {
    @Override
    public GamingChairEntity create(GamingChairDTO dto) {
        return null;
    }

    @Override
    public GamingChairEntity get(String id) {
        return null;
    }

    @Override
    public GamingChairEntity update(String id, GamingChairDTO dto) {
        return null;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
