package com.example.pcmarket.controller;

import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.ComputerDto;
import com.example.pcmarket.service.ComputerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/computer")
public class ComputerController {

    private final ComputerService service;

    @PostMapping("/create")
    public CommonResult<?> addComputer(@RequestBody ComputerDto computerDto) {
        return service.create(computerDto);
    }

}
