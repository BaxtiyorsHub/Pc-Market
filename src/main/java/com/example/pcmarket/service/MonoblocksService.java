package com.example.pcmarket.service;

import com.example.pcmarket.entity.Monoblocks;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.MonoblocksDto;

import java.util.List;

public interface MonoblocksService {

    CommonResult<?> create(MonoblocksDto monoblocksDto);

    CommonResult<?> readById(Long id);

    CommonResult<?> update(MonoblocksDto monoblocksDto, Long id);

    CommonResult<?> delete(Long id);

    List<Monoblocks> getAll();

}
