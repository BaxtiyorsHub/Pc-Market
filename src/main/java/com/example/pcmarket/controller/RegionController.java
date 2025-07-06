package com.example.pcmarket.controller;

import com.example.pcmarket.entity.RegionEntity;
import com.example.pcmarket.payload.RegionDTO;
import com.example.pcmarket.service.RegionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/region")
@RequiredArgsConstructor
public class RegionController {

    private final RegionService regionService;

    @PostMapping("/create")
    public ResponseEntity<RegionEntity> createRegion(
            @RequestBody RegionDTO regionDTO
    ){
        return ResponseEntity.ok(regionService.create(regionDTO));
    }
}
