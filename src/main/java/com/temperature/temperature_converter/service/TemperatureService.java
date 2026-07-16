package com.temperature.temperature_converter.service;

import com.temperature.temperature_converter.constant.TemperatureUnit;
import com.temperature.temperature_converter.dto.TemperatureRequest;
import com.temperature.temperature_converter.dto.TemperatureResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TemperatureService {

    private static final Logger logger = LoggerFactory.getLogger(TemperatureService.class);

    public TemperatureResponse convertTemperature(TemperatureRequest request) {

        logger.info("Temperature conversion request received");

        double value = request.getValue();
        TemperatureUnit fromUnit = request.getFromUnit();
        TemperatureUnit toUnit = request.getToUnit();

        logger.info("Converting {} from {} to {}", value, fromUnit, toUnit);

        double result;

        if (fromUnit == toUnit) {
            result = value;
        } else if (fromUnit == TemperatureUnit.CELSIUS && toUnit == TemperatureUnit.FAHRENHEIT) {
            result = (value * 9 / 5) + 32;
        } else if (fromUnit == TemperatureUnit.CELSIUS && toUnit == TemperatureUnit.KELVIN) {
            result = value + 273.15;
        } else if (fromUnit == TemperatureUnit.FAHRENHEIT && toUnit == TemperatureUnit.CELSIUS) {
            result = (value - 32) * 5 / 9;
        } else if (fromUnit == TemperatureUnit.FAHRENHEIT && toUnit == TemperatureUnit.KELVIN) {
            result = (value - 32) * 5 / 9 + 273.15;
        } else if (fromUnit == TemperatureUnit.KELVIN && toUnit == TemperatureUnit.CELSIUS) {
            result = value - 273.15;
        } else if (fromUnit == TemperatureUnit.KELVIN && toUnit == TemperatureUnit.FAHRENHEIT) {
            result = (value - 273.15) * 9 / 5 + 32;
        } else {
            logger.error("Invalid temperature conversion request");
            throw new IllegalArgumentException("Invalid Temperature Units");
        }

        logger.info("Conversion completed successfully. Result: {}", result);

        return new TemperatureResponse(result, "Conversion Successful");
    }

}