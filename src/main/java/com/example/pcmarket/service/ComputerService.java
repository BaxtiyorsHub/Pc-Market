package com.example.pcmarket.service;

import com.example.pcmarket.entity.Computer;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.ComputerDto;

import java.util.List;

public interface ComputerService {


    CommonResult<?> create(ComputerDto computerDto);


    CommonResult<?> readById(Long id);

    List<Computer> getAll();

    CommonResult<?> update(ComputerDto computerDto, Long id);

    CommonResult<?> delete(Long id);

}
