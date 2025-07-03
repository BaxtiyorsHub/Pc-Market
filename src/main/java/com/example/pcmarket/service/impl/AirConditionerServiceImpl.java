package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.AirConditionerEntity;
import com.example.pcmarket.mapper.AirConditionerMapper;
import com.example.pcmarket.payload.AirConditionerDTO;
import com.example.pcmarket.repository.AirConditionerRepository;
import com.example.pcmarket.service.AirConditionerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class AirConditionerServiceImpl
        extends BaseServiceImpl<AirConditionerRepository, AirConditionerMapper,AirConditionerDTO,AirConditionerEntity>
        implements AirConditionerService {

    public AirConditionerServiceImpl(AirConditionerRepository repository, AirConditionerMapper mapper) {
        super(repository, mapper);
    }
}
