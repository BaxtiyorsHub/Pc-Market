package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.AccessoriesEntity;
import com.example.pcmarket.mapper.AccessoriesMapper;
import com.example.pcmarket.payload.AccessoriesDTO;
import com.example.pcmarket.repository.AccessoriesRepository;
import com.example.pcmarket.service.AccessoriesService;
import org.springframework.stereotype.Service;

@Service
public class AccessoriesServiceImpl
        extends BaseServiceImpl<AccessoriesRepository,AccessoriesMapper,AccessoriesDTO,AccessoriesEntity>
        implements AccessoriesService {

    public AccessoriesServiceImpl(AccessoriesRepository repository, AccessoriesMapper mapper) {
        super(repository, mapper);
    }
}
