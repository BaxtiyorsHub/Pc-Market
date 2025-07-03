package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.PlayStationEntity;
import com.example.pcmarket.mapper.PlayStationMapper;
import com.example.pcmarket.payload.PlayStationDTO;
import com.example.pcmarket.repository.PlayStationRepository;
import com.example.pcmarket.service.PlayStationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class PlayStationServiceImpl
        extends BaseServiceImpl<PlayStationRepository, PlayStationMapper, PlayStationDTO, PlayStationEntity>
        implements PlayStationService {

    public PlayStationServiceImpl(PlayStationRepository repository, PlayStationMapper mapper) {
        super(repository, mapper);
    }
}
