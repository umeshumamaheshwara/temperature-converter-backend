package com.temperature.temperature_converter.controller;

import com.temperature.temperature_converter.dto.TemperatureRequest;
import com.temperature.temperature_converter.dto.TemperatureResponse;
import com.temperature.temperature_converter.service.TemperatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/temperature")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class TemperatureConverterController {

    private final TemperatureService temperatureService;

    @PostMapping("/convert")
    public ResponseEntity<TemperatureResponse> convertTemperature(
            @RequestBody TemperatureRequest request) {

        TemperatureResponse response = temperatureService.convertTemperature(request);

        return ResponseEntity.ok(response);
    }
}