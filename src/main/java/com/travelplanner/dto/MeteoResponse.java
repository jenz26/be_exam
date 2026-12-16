package com.travelplanner.dto;

import java.util.List;

public record MeteoResponse(
        Long destinationId,
        String citta,
        String paese,
        String regione,
        Double latitudine,
        Double longitudine,
        String fusoOrario,
        String periodo,
        String fonte,
        List<GiornoMeteoResponse> previsioni
) {
}
