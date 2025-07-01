package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.Monoblocks;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.MonoblocksDto;
import com.example.pcmarket.repository.MonoblocksRepository;
import com.example.pcmarket.service.MonoblocksService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MonoblocksServiceImpl implements MonoblocksService {

    private final MonoblocksRepository monoblocksRepository;

    @Override
    public CommonResult<?> create(MonoblocksDto monoblocksDto) {
        Optional<Monoblocks> byId = monoblocksRepository.findById(monoblocksDto.getId());
        if (byId.isPresent()) {
            String message = monoblocksDto.getName() + " nomli monoblocks allaqachon mavjud!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Monoblocks monoblocks = new Monoblocks();
        setFields(monoblocks, monoblocksDto);
        String message = monoblocksDto.getName() + " nomli monoblocks yaratildi!";
        return CommonResult.ok(message, HttpStatus.CREATED).getBody();
    }

    @Override
    public CommonResult<?> readById(Long id) {
        Optional<Monoblocks> byId = monoblocksRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li monoblocks mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Monoblocks monoblocks = byId.get();
        return CommonResult.ok(monoblocks).getBody();
    }

    @Override
    public List<Monoblocks> getAll() {
        return monoblocksRepository.findAll();
    }

    @Override
    public CommonResult<?> update(MonoblocksDto monoblocksDto, Long id) {
        Optional<Monoblocks> byId = monoblocksRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li monoblocks mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Monoblocks monoblocks = byId.get();
        setFields(monoblocks, monoblocksDto);
        String message = monoblocksDto.getName() + " nomli monoblocks tahrirlandi!";
        return CommonResult.ok(message, HttpStatus.ACCEPTED).getBody();
    }

    @Override
    public CommonResult<?> delete(Long id) {
        Optional<Monoblocks> byId = monoblocksRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li monoblocks mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        monoblocksRepository.deleteById(id);
        return CommonResult.ok("deleted", HttpStatus.ACCEPTED).getBody();
    }

    private void setFields(Monoblocks monoblocks, MonoblocksDto monoblocksDto) {
        monoblocks.setId(monoblocksDto.getId());
        monoblocks.setName(monoblocksDto.getName());
        monoblocks.setPrice(monoblocksDto.getPrice());
        monoblocks.setBrand(monoblocksDto.getBrand());
        monoblocks.setProcessor(monoblocksDto.getProcessor());
        monoblocks.setHardDisk(monoblocksDto.getHardDisk());
        monoblocks.setSsd(monoblocksDto.getSsd());
        monoblocks.setRam(monoblocksDto.getRam());
        monoblocks.setScreenDiagonal(monoblocksDto.getScreenDiagonal());
        monoblocksRepository.save(monoblocks);
    }

}
