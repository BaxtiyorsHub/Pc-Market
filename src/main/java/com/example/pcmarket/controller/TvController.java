package com.example.pcmarket.controller;

import com.example.pcmarket.service.TvService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/tv")
public class TvController {

    private final TvService tvService;


}
