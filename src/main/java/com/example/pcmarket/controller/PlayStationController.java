package com.example.pcmarket.controller;

import com.example.pcmarket.service.PlayStationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/playstation")
public class PlayStationController {

    private final PlayStationService playStationService;
}
