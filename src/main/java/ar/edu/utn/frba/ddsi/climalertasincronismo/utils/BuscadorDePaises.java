package ar.edu.utn.frba.ddsi.climalertasincronismo.utils;

import ar.edu.utn.frba.ddsi.climalertasincronismo.config.WeatherApiProperties;
import ar.edu.utn.frba.ddsi.climalertasincronismo.dtos.datosClimaticos.DatosClimaticosDTO;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

public class BuscadorDePaises {

    private final RestTemplate restTemplate;
    private final WeatherApiProperties properties;

    public BuscadorDePaises(RestTemplate restTemplate,
                            WeatherApiProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

    public DatosClimaticosDTO obtenerClimaActual(String ubicacion) {

        URI uri = UriComponentsBuilder
                .fromUriString(properties.getBaseUrl())
                .path("/current.json")
                .queryParam("key", properties.getApiKey())
                .queryParam("q", ubicacion)
                .build()
                .toUri();

        return restTemplate.getForObject(uri, DatosClimaticosDTO.class);
    }

}
