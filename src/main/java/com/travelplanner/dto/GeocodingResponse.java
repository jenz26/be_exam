package com.travelplanner.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

// Forma della risposta esterna: non e' un'entita' del database.
@JsonIgnoreProperties(ignoreUnknown = true)
public record GeocodingResponse(List<Localita> results) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Localita(
            String name,
            String country,
            String admin1,
            Double latitude,
            Double longitude
    ) {
    }
}
