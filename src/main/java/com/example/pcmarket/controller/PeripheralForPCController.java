package com.example.pcmarket.controller;

import com.example.pcmarket.service.PeripheralService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/peripheral-for-pc")
@RequiredArgsConstructor
public class PeripheralForPCController {

    private final PeripheralService peripheralService;
}
