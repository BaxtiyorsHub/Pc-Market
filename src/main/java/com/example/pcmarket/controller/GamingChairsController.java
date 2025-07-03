package com.example.pcmarket.controller;

import com.example.pcmarket.service.GamingChairsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/gaming-chairs")
public class GamingChairsController {

    private final GamingChairsService gamingChairsService;
}
