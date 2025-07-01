package com.example.pcmarket.controller;

import com.example.pcmarket.entity.Monoblocks;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.MonoblocksDto;
import com.example.pcmarket.service.MonoblocksService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/monoblocks")
public class MonoblocksController {

    private final MonoblocksService service;

    @PostMapping("/create")
    public CommonResult<?> addMonoblocks(@RequestBody MonoblocksDto monoblocksDto) {
        return service.create(monoblocksDto);
    }

    @GetMapping("/read-by-id/{id}")
    public CommonResult<?> readMonoblocksById(@PathVariable Long id) {
        return service.readById(id);
    }

    @GetMapping("/read-all")
    public List<Monoblocks> readAllMonoblocks() {
        return service.getAll();
    }

    @PutMapping("/update-by-id/{id}")
    public CommonResult<?> updateMonoblocksById(@RequestBody MonoblocksDto monoblocksDto, @PathVariable Long id) {
        return service.update(monoblocksDto, id);
    }

    @DeleteMapping("delete-by-id/{id}")
    public CommonResult<?> deleteMonoblocksById(@PathVariable Long id) {
        return service.delete(id);
    }

}
