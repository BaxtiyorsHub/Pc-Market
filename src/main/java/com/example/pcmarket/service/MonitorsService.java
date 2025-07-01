package com.example.pcmarket.service;

import com.example.pcmarket.entity.Monitors;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.MonitorsDto;

import java.util.List;

public interface MonitorsService {

    CommonResult<?> create(MonitorsDto monitorsDto);

    CommonResult<?> readById(Long id);

    CommonResult<?> update(MonitorsDto monitorsDto, Long id);

    CommonResult<?> delete(Long id);

    List<Monitors> getAll();

}
