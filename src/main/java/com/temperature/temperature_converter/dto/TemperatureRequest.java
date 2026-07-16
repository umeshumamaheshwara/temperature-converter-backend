package com.temperature.temperature_converter.dto;


import com.temperature.temperature_converter.constant.TemperatureUnit;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemperatureRequest {

    @NotNull(message = "Temperature value is required")
    private Double value;

    @NotNull(message = "From Unit is required")
    private TemperatureUnit fromUnit;

    @NotNull(message = "To Unit is required")
    private TemperatureUnit toUnit;
}
