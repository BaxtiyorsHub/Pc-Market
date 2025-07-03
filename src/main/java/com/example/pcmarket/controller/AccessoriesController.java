package com.example.pcmarket.controller;

import com.example.pcmarket.service.AccessoriesService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/accessories")
public class AccessoriesController {

    private final AccessoriesService accessoriesService;
}
