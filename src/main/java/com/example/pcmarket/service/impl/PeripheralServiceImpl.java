package com.example.pcmarket.service.impl;

import com.example.pcmarket.base.impl.BaseServiceImpl;
import com.example.pcmarket.entity.PeripheralEntity;
import com.example.pcmarket.mapper.PeripheralMapper;
import com.example.pcmarket.payload.PeripheralDTO;
import com.example.pcmarket.repository.PeripheralRepository;
import com.example.pcmarket.service.PeripheralService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class PeripheralServiceImpl
        extends BaseServiceImpl<PeripheralRepository, PeripheralMapper, PeripheralDTO, PeripheralEntity>
        implements PeripheralService {

    public PeripheralServiceImpl(PeripheralRepository repository, PeripheralMapper mapper) {
        super(repository, mapper);
    }
}
