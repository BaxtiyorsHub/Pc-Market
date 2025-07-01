package com.example.pcmarket.controller;

import com.example.pcmarket.entity.Monitors;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.MonitorsDto;
import com.example.pcmarket.service.MonitorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/monitors")
public class MonitorsController {

    private final MonitorsService service;

    @PostMapping("/create")
    public CommonResult<?> addMonitors(@RequestBody MonitorsDto monitorsDto) {
        return service.create(monitorsDto);
    }

    @GetMapping("/read-by-id/{id}")
    public CommonResult<?> readMonitorsById(@PathVariable Long id) {
        return service.readById(id);
    }

    @GetMapping("/read-all")
    public List<Monitors> readAllMonitors() {
        return service.getAll();
    }

    @PutMapping("/update-by-id/{id}")
    public CommonResult<?> updateMonitorsById(@RequestBody MonitorsDto monitorsDto, @PathVariable Long id) {
        return service.update(monitorsDto, id);
    }

    @DeleteMapping("delete-by-id/{id}")
    public CommonResult<?> deleteMonitorsById(@PathVariable Long id) {
        return service.delete(id);
    }

}
