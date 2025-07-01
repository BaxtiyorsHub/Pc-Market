package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.Laptop;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.LaptopDto;
import com.example.pcmarket.repository.LaptopRepository;
import com.example.pcmarket.service.LaptopService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LaptopServiceImpl implements LaptopService {

    private final LaptopRepository laptopRepository;

    @Override
    public CommonResult<?> create(LaptopDto laptopDto) {
        Optional<Laptop> byId = laptopRepository.findById(laptopDto.getId());
        if (byId.isPresent()) {
            String message = laptopDto.getName() + " nomli laptop allaqachon mavjud!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Laptop laptop = new Laptop();
        setFields(laptop, laptopDto);
        String message = laptopDto.getName() + " nomli laptop yaratildi!";
        return CommonResult.ok(message, HttpStatus.CREATED).getBody();
    }

    @Override
    public CommonResult<?> readById(Long id) {
        Optional<Laptop> byId = laptopRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li laptop mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Laptop laptop = byId.get();
        return CommonResult.ok(laptop).getBody();
    }

    @Override
    public List<Laptop> getAll() {
        return laptopRepository.findAll();
    }

    @Override
    public CommonResult<?> update(LaptopDto laptopDto, Long id) {
        Optional<Laptop> byId = laptopRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li laptop mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Laptop laptop = byId.get();
        setFields(laptop, laptopDto);
        String message = laptopDto.getName() + " nomli laptop tahrirlandi!";
        return CommonResult.ok(message, HttpStatus.ACCEPTED).getBody();
    }

    @Override
    public CommonResult<?> delete(Long id) {
        Optional<Laptop> byId = laptopRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li laptop mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        laptopRepository.deleteById(id);
        return CommonResult.ok("deleted", HttpStatus.ACCEPTED).getBody();
    }

    private void setFields(Laptop laptop, LaptopDto laptopDto) {
        laptop.setId(laptopDto.getId());
        laptop.setName(laptopDto.getName());
        laptop.setPrice(laptopDto.getPrice());
        laptop.setBrand(laptopDto.getBrand());
        laptop.setCpu(laptopDto.getCpu());
        laptop.setRam(laptopDto.getRam());
        laptop.setHardDisk(laptopDto.getHardDisk());
        laptop.setVideoMup(laptopDto.getVideoMup());
        laptop.setSsd(laptopDto.getSsd());
        laptop.setScreenDiagonal(laptopDto.getScreenDiagonal());
        laptopRepository.save(laptop);
    }
}
