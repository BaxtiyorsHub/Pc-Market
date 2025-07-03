package com.example.pcmarket.controller;

import com.example.pcmarket.service.AirConditionerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequiredArgsConstructor
@RestController
@RequestMapping("/air-conditioner")
public class AirConditionerController {

    private final AirConditionerService airConditionerService;

}
