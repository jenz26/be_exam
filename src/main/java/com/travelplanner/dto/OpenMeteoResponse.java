package com.travelplanner.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record OpenMeteoResponse(String timezone, DatiGiornalieri daily) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record DatiGiornalieri(
            List<LocalDate> time,
            @JsonProperty("temperature_2m_min") List<Double> temperatureMinime,
            @JsonProperty("temperature_2m_max") List<Double> temperatureMassime,
            @JsonProperty("precipitation_sum") List<Double> precipitazioni
    ) {
    }
}
