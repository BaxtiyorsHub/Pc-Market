package com.example.pcmarket.service;

import com.example.pcmarket.entity.Printer;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.PrinterDto;

import java.util.List;

public interface PrinterService {

    CommonResult<?> create(PrinterDto printerDto);

    CommonResult<?> readById(Long id);

    CommonResult<?> update(PrinterDto printerDto, Long id);

    CommonResult<?> delete(Long id);

    List<Printer> getAll();

}
