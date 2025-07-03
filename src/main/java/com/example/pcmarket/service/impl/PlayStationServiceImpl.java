package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.PlayStationEntity;
import com.example.pcmarket.payload.PlayStationDTO;
import com.example.pcmarket.service.PlayStationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlayStationServiceImpl implements PlayStationService {

    @Override
    public PlayStationEntity create(PlayStationDTO dto) {
        return null;
    }

    @Override
    public PlayStationEntity get(String id) {
        return null;
    }

    @Override
    public PlayStationEntity update(String id, PlayStationDTO dto) {
        return null;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
