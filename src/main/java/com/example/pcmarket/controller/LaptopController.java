package com.example.pcmarket.controller;

import com.example.pcmarket.entity.Laptop;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.LaptopDto;
import com.example.pcmarket.service.LaptopService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/laptop")
public class LaptopController {

    private final LaptopService service;

    @PostMapping("/create")
    public CommonResult<?> addLaptop(@RequestBody LaptopDto laptopDto) {
        return service.create(laptopDto);
    }

    @GetMapping("/read-by-id/{id}")
    public CommonResult<?> readLaptopById(@PathVariable Long id) {
        return service.readById(id);
    }

    @GetMapping("/read-all")
    public List<Laptop> readAllLaptop() {
        return service.getAll();
    }

    @PutMapping("/update-by-id/{id}")
    public CommonResult<?> updateLaptopById(@RequestBody LaptopDto laptopDto, @PathVariable Long id) {
        return service.update(laptopDto, id);
    }

    @DeleteMapping("delete-by-id/{id}")
    public CommonResult<?> deleteLaptopById(@PathVariable Long id) {
        return service.delete(id);
    }

}
