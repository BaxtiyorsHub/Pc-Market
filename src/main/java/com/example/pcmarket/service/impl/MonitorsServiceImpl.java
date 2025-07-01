package com.example.pcmarket.service.impl;

import com.example.pcmarket.entity.Monitors;
import com.example.pcmarket.otherHelper.CommonResult;
import com.example.pcmarket.payload.MonitorsDto;
import com.example.pcmarket.repository.MonitorsRepository;
import com.example.pcmarket.service.MonitorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MonitorsServiceImpl implements MonitorsService {

    private final MonitorsRepository monitorsRepository;

    @Override
    public CommonResult<?> create(MonitorsDto monitorsDto) {
        Optional<Monitors> byId = monitorsRepository.findById(monitorsDto.getId());
        if (byId.isPresent()) {
            String message = monitorsDto.getName() + " nomli monitors allaqachon mavjud!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Monitors monitors = new Monitors();
        setFields(monitors, monitorsDto);
        String message = monitorsDto.getName() + " nomli monitors yaratildi!";
        return CommonResult.ok(message, HttpStatus.CREATED).getBody();
    }

    @Override
    public CommonResult<?> readById(Long id) {
        Optional<Monitors> byId = monitorsRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li monitors mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Monitors monitors = byId.get();
        return CommonResult.ok(monitors).getBody();
    }

    @Override
    public List<Monitors> getAll() {
        return monitorsRepository.findAll();
    }

    @Override
    public CommonResult<?> update(MonitorsDto monitorsDto, Long id) {
        Optional<Monitors> byId = monitorsRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li monitors mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        Monitors monitors = byId.get();
        setFields(monitors, monitorsDto);
        String message = monitorsDto.getName() + " nomli monitors tahrirlandi!";
        return CommonResult.ok(message, HttpStatus.ACCEPTED).getBody();
    }

    @Override
    public CommonResult<?> delete(Long id) {
        Optional<Monitors> byId = monitorsRepository.findById(id);
        if (byId.isEmpty()) {
            String message = "Bunday " + id + " li monitors mavjud emas!";
            return CommonResult.error(message, HttpStatus.BAD_REQUEST).getBody();
        }
        monitorsRepository.deleteById(id);
        return CommonResult.ok("deleted", HttpStatus.ACCEPTED).getBody();
    }

    private void setFields(Monitors monitors, MonitorsDto monitorsDto) {
        monitors.setId(monitorsDto.getId());
        monitors.setName(monitorsDto.getName());
        monitors.setPrice(monitorsDto.getPrice());
        monitors.setBrand(monitorsDto.getBrand());
        monitors.setBuiltInSpeakers(monitorsDto.getBuiltInSpeakers());
        monitors.setResponseTime(monitorsDto.getResponseTime());
        monitors.setScreenResolution(monitorsDto.getScreenResolution());
        monitors.setDisplayMatrix(monitorsDto.getDisplayMatrix());
        monitors.setScreenRefreshRate(monitorsDto.getScreenRefreshRate());
        monitors.setScreenDiagonal(monitorsDto.getScreenDiagonal());
        monitors.setCurvedScreen(monitorsDto.getCurvedScreen());
        monitors.setVideoConnectors(monitorsDto.getVideoConnectors());
        monitorsRepository.save(monitors);
    }
}
