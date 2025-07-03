package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.GamingChairEntity;
import com.example.pcmarket.mapper.GamingChairMapper;
import com.example.pcmarket.payload.GamingChairDTO;
import com.example.pcmarket.repository.GamingChairRepository;
import com.example.pcmarket.service.GamingChairsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class GamingChairServiceImpl
        extends BaseServiceImpl<GamingChairRepository, GamingChairMapper, GamingChairDTO, GamingChairEntity>
        implements GamingChairsService {

    public GamingChairServiceImpl(GamingChairRepository repository, GamingChairMapper mapper) {
        super(repository, mapper);
    }
}
