package com.example.pcmarket.service;

import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.ComputerDto;

public interface ComputerService {


    CommonResult<?> create(ComputerDto computerDto);


}
