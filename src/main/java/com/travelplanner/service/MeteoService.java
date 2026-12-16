package com.travelplanner.service;

import com.travelplanner.dto.GeocodingResponse;
import com.travelplanner.dto.GiornoMeteoResponse;
import com.travelplanner.dto.MeteoResponse;
import com.travelplanner.dto.OpenMeteoResponse;
import com.travelplanner.entity.Destination;
import com.travelplanner.exception.LocalitaMeteoNonTrovataException;
import com.travelplanner.exception.ServizioMeteoException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class MeteoService {

    private final RestClient meteoRestClient;

    public MeteoService(RestClient meteoRestClient) {
        this.meteoRestClient = meteoRestClient;
    }

    public MeteoResponse previsioni(Destination destinazione) {
        try {
            GeocodingResponse.Localita localita = cercaLocalita(destinazione);
            OpenMeteoResponse meteo = richiediPrevisioni(localita);
            List<GiornoMeteoResponse> giorni = creaGiorni(meteo.daily());

            return new MeteoResponse(
                    destinazione.getId(), localita.name(), localita.country(), localita.admin1(),
                    localita.latitude(), localita.longitude(), meteo.timezone(),
                    "Prossimi 7 giorni, da oggi nel fuso della destinazione",
                    "Meteo: Open-Meteo (https://open-meteo.com/); località: GeoNames (https://www.geonames.org/)",
                    giorni
            );
        } catch (RestClientException errore) {
            throw new ServizioMeteoException();
        }
    }

    private GeocodingResponse.Localita cercaLocalita(Destination destinazione) {
        String codicePaese = codicePaese(destinazione.getPaese());
        URI ricercaUri = UriComponentsBuilder
                .fromUriString("https://geocoding-api.open-meteo.com/v1/search")
                .queryParam("name", "{citta}")
                .queryParam("countryCode", codicePaese)
                .queryParam("count", 1)
                .queryParam("language", "it")
                .queryParam("format", "json")
                .encode().buildAndExpand(destinazione.getCitta().trim()).toUri();

        GeocodingResponse geocoding = this.meteoRestClient.get().uri(ricercaUri)
                .retrieve().body(GeocodingResponse.class);
        if (geocoding == null) {
            throw new ServizioMeteoException();
        }
        if (geocoding.results() == null || geocoding.results().isEmpty()) {
            throw new LocalitaMeteoNonTrovataException();
        }

        GeocodingResponse.Localita localita = geocoding.results().get(0);
        if (localita == null || localita.name() == null || localita.country() == null
                || localita.latitude() == null || localita.longitude() == null) {
            throw new ServizioMeteoException();
        }
        return localita;
    }

    private OpenMeteoResponse richiediPrevisioni(GeocodingResponse.Localita localita) {
        URI meteoUri = UriComponentsBuilder.fromUriString("https://api.open-meteo.com/v1/forecast")
                .queryParam("latitude", localita.latitude())
                .queryParam("longitude", localita.longitude())
                .queryParam("daily", "temperature_2m_min,temperature_2m_max,precipitation_sum")
                .queryParam("temperature_unit", "celsius")
                .queryParam("precipitation_unit", "mm")
                .queryParam("timezone", "auto")
                .queryParam("forecast_days", 7)
                .build().encode().toUri();

        OpenMeteoResponse meteo = this.meteoRestClient.get().uri(meteoUri)
                .retrieve().body(OpenMeteoResponse.class);

        if (meteo == null || meteo.timezone() == null || meteo.daily() == null) {
            throw new ServizioMeteoException();
        }
        return meteo;
    }

    private List<GiornoMeteoResponse> creaGiorni(OpenMeteoResponse.DatiGiornalieri dati) {
        if (!setteElementi(dati.time()) || !setteElementi(dati.temperatureMinime())
                || !setteElementi(dati.temperatureMassime()) || !setteElementi(dati.precipitazioni())) {
            throw new ServizioMeteoException();
        }

        List<GiornoMeteoResponse> giorni = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            if (dati.time().get(i) == null) {
                throw new ServizioMeteoException();
            }
            giorni.add(new GiornoMeteoResponse(
                    dati.time().get(i), dati.temperatureMinime().get(i),
                    dati.temperatureMassime().get(i), dati.precipitazioni().get(i)
            ));
        }
        return giorni;
    }

    private String codicePaese(String paese) {
        // Java conosce i codici ISO: accettiamo IT, Italia o Italy, senza una nuova API.
        for (String codice : Locale.getISOCountries()) {
            Locale nazione = new Locale("", codice);
            if (codice.equalsIgnoreCase(paese.trim())
                    || nazione.getDisplayCountry(Locale.ITALIAN).equalsIgnoreCase(paese.trim())
                    || nazione.getDisplayCountry(Locale.ENGLISH).equalsIgnoreCase(paese.trim())) {
                return codice;
            }
        }
        throw new LocalitaMeteoNonTrovataException();
    }

    private boolean setteElementi(List<?> valori) {
        return valori != null && valori.size() == 7;
    }
}
