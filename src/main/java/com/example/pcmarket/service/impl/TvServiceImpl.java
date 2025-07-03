package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.TvEntity;
import com.example.pcmarket.mapper.TvMapper;
import com.example.pcmarket.payload.TvDTO;
import com.example.pcmarket.repository.TvRepository;
import com.example.pcmarket.service.TvService;
import org.springframework.stereotype.Service;

@Service
public class TvServiceImpl
        extends BaseServiceImpl<TvRepository, TvMapper, TvDTO, TvEntity>
        implements TvService {

    public TvServiceImpl(TvRepository repository, TvMapper mapper) {
        super(repository, mapper);
    }
}
