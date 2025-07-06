package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.RegionEntity;
import com.example.pcmarket.mapper.RegionMapper;
import com.example.pcmarket.payload.RegionDTO;
import com.example.pcmarket.repository.RegionRepository;
import com.example.pcmarket.service.RegionService;
import org.springframework.stereotype.Service;

@Service
public class RegionServiceImpl
        extends BaseServiceImpl<
        RegionRepository, RegionMapper, RegionDTO, RegionEntity>
        implements RegionService {

    public RegionServiceImpl(RegionRepository repository, RegionMapper mapper) {
        super(repository, mapper);
    }
}