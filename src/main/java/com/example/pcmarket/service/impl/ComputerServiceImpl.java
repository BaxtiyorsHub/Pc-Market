package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.Computer;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.ComputerDto;
import com.example.pcmarket.repository.ComputerRepository;
import com.example.pcmarket.service.ComputerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ComputerServiceImpl implements ComputerService {

    private final ComputerRepository computerRepository;

    @Override
    public CommonResult<?> create(ComputerDto computerDto) {
        Optional<Computer> byId = computerRepository.findById(computerDto.getId());
        if (byId.isPresent()) {
            String message = computerDto.getName() + " already exists";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }

        Computer computer = new Computer();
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
        String message = computerDto.getName() + " has been created";
        return CommonResult.ok(message, HttpStatus.CREATED).getBody();
    }
}
