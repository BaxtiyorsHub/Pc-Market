package com.example.pcmarket.controller;

import com.example.pcmarket.entity.Printer;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.PrinterDto;
import com.example.pcmarket.service.PrinterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/printer")
public class PrinterController {

    private final PrinterService service;

    @PostMapping("/create")
    public CommonResult<?> addPrinter(@RequestBody PrinterDto printerDto) {
        return service.create(printerDto);
    }

    @GetMapping("/read-by-id/{id}")
    public CommonResult<?> readPrinterById(@PathVariable Long id) {
        return service.readById(id);
    }

    @GetMapping("/read-all")
    public List<Printer> readAllPrinter() {
        return service.getAll();
    }

    @PutMapping("/update-by-id/{id}")
    public CommonResult<?> updatePrinterById(@RequestBody PrinterDto printerDto, @PathVariable Long id) {
        return service.update(printerDto, id);
    }

    @DeleteMapping("delete-by-id/{id}")
    public CommonResult<?> deletePrinterById(@PathVariable Long id) {
        return service.delete(id);
    }

}
