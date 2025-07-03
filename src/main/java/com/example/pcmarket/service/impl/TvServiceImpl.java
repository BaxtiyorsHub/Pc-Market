package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.TvEntity;
import com.example.pcmarket.payload.TvDTO;
import com.example.pcmarket.service.TvService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TvServiceImpl implements TvService {

    @Override
    public TvEntity create(TvDTO dto) {
        return null;
    }

    @Override
    public TvEntity get(String id) {
        return null;
    }

    @Override
    public TvEntity update(String id, TvDTO dto) {
        return null;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
