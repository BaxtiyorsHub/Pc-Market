package com.example.pcmarket.service;

import com.example.pcmarket.entity.Laptop;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.LaptopDto;

import java.util.List;

public interface LaptopService {

    CommonResult<?> create(LaptopDto laptopDto);

    CommonResult<?> readById(Long id);

    CommonResult<?> update(LaptopDto laptopDto, Long id);

    CommonResult<?> delete(Long id);

    List<Laptop> getAll();

}
