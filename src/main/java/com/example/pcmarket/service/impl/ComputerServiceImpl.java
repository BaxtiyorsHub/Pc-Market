package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.Computer;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.ComputerDto;
import com.example.pcmarket.repository.ComputerRepository;
import com.example.pcmarket.service.ComputerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ComputerServiceImpl implements ComputerService {

    private final ComputerRepository computerRepository;

    @Override
    public CommonResult<?> create(ComputerDto computerDto) {
        Optional<Computer> byId = computerRepository.findById(computerDto.getId());
        if (byId.isPresent()) {
            String message = computerDto.getName() + " nomli computer allaqachon mavjud!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }

        Computer computer = new Computer();
        setFields(computer, computerDto);
        String message = computerDto.getName() + " nomli computer yaratildi!";
        return CommonResult.ok(message, HttpStatus.CREATED).getBody();
    }

    @Override
    public CommonResult<?> readById(Long id) {
        Optional<Computer> byId = computerRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " - idli computer mavjud emas";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Computer computer = byId.get();
        return CommonResult.ok(computer).getBody();
    }

    @Override
    public List<Computer> getAll() {
        return computerRepository.findAll();
    }

    @Override
    public CommonResult<?> update(ComputerDto computerDto, Long id) {
        Optional<Computer> byId = computerRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " - idli computer mavjud emas";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Computer computer = byId.get();
        setFields(computer, computerDto);
        String message = computerDto.getName() + " nomli computer tahrirlandi!";
        return CommonResult.ok(message, HttpStatus.ACCEPTED).getBody();
    }

    @Override
    public CommonResult<?> delete(Long id) {
        Optional<Computer> byId = computerRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " - idli computer mavjud emas";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }

        computerRepository.deleteById(id);
        return CommonResult.ok("deleted", HttpStatus.ACCEPTED).getBody();
    }

    private void setFields(Computer computer, ComputerDto computerDto) {
        computer.setId(computerDto.getId());
        computer.setName(computerDto.getName());
        computer.setPrice(computerDto.getPrice());
        computer.setBrand(computerDto.getBrand());
        computer.setMotherboard(computerDto.getMotherboard());
        computer.setCpu(computerDto.getCpu());
        computer.setRam(computerDto.getRam());
        computer.setHardDisk(computerDto.getHardDisk());
        computer.setVideoMup(computerDto.getVideoMup());
        computer.setSsd(computerDto.getSsd());
        computerRepository.save(computer);
    }

}
