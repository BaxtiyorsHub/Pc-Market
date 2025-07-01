package com.example.pcmarket.controller;

import com.example.pcmarket.entity.Computer;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.ComputerDto;
import com.example.pcmarket.service.ComputerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/computer")
public class ComputerController {

    private final ComputerService service;

    @PostMapping("/create")
    public CommonResult<?> addComputer(@RequestBody ComputerDto computerDto) {
        return service.create(computerDto);
    }

    @GetMapping("/read-by-id/{id}")
    public CommonResult<?> readComputerById(@PathVariable Long id) {
        return service.readById(id);
    }

    @GetMapping("/read-all")
    public List<Computer> readAllComputer() {
        return service.getAll();
    }

    @PutMapping("/update-by-id/{id}")
    public CommonResult<?> updateComputerById(@RequestBody ComputerDto computerDto, @PathVariable Long id) {
        return service.update(computerDto, id);
    }

    @DeleteMapping("delete-by-id/{id}")
    public CommonResult<?> deleteComputerById(@PathVariable Long id) {
        return service.delete(id);
    }

}
