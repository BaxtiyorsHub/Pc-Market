package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.Printer;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.PrinterDto;
import com.example.pcmarket.repository.PrinterRepository;
import com.example.pcmarket.service.PrinterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PrinterServiceImpl implements PrinterService {

    private final PrinterRepository printerRepository;

    @Override
    public CommonResult<?> create(PrinterDto printerDto) {
        Optional<Printer> byId = printerRepository.findById(printerDto.getId());
        if (byId.isPresent()) {
            String message = printerDto.getName() + " nomli printer allaqachon mavjud!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Printer printer = new Printer();
        setFields(printer, printerDto);
        String message = printerDto.getName() + " nomli printer yaratildi!";
        return CommonResult.ok(message, HttpStatus.CREATED).getBody();
    }

    @Override
    public CommonResult<?> readById(Long id) {
        Optional<Printer> byId = printerRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li printer mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Printer printer = byId.get();
        return CommonResult.ok(printer).getBody();
    }

    @Override
    public List<Printer> getAll() {
        return printerRepository.findAll();
    }

    @Override
    public CommonResult<?> update(PrinterDto printerDto, Long id) {
        Optional<Printer> byId = printerRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li printer mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Printer printer = byId.get();
        setFields(printer, printerDto);
        String message = printerDto.getName() + " nomli printer tahrirlandi!";
        return CommonResult.ok(message, HttpStatus.ACCEPTED).getBody();
    }

    @Override
    public CommonResult<?> delete(Long id) {
        Optional<Printer> byId = printerRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li printer mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        printerRepository.deleteById(id);
        return CommonResult.ok("deleted", HttpStatus.ACCEPTED).getBody();
    }

    private void setFields(Printer printer, PrinterDto printerDto) {
        printer.setId(printerDto.getId());
        printer.setName(printerDto.getName());
        printer.setPrice(printerDto.getPrice());
        printer.setBrand(printerDto.getBrand());
        printer.setBlackAndWhitePrintSpeed(printerDto.getBlackAndWhitePrintSpeed());
        printer.setDeviceFunctions(printerDto.getDeviceFunctions());
        printer.setColorPrintSpeed(printerDto.getColorPrintSpeed());
        printer.setMaximumFormat(printerDto.getMaximumFormat());
        printer.setDoubleSidedPrinting(printerDto.getDoubleSidedPrinting());
        printer.setConnectivityOptions(printerDto.getConnectivityOptions());
        printer.setPrintingTechnology(printerDto.getPrintingTechnology());
        printer.setPrintColor(printerDto.getPrintColor());
        printerRepository.save(printer);
    }

}
