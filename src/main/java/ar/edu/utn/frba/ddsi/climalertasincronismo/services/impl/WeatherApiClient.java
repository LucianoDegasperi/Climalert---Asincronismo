package ar.edu.utn.frba.ddsi.climalertasincronismo.services.impl;

import ar.edu.utn.frba.ddsi.climalertasincronismo.config.WeatherApiProperties;
import ar.edu.utn.frba.ddsi.climalertasincronismo.dtos.datosClimaticos.DatosClimaticosDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherApiClient {

    private final RestTemplate restTemplate;
    private final WeatherApiProperties properties;


    public WeatherApiClient(RestTemplate restTemplate,
                            WeatherApiProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

    public DatosClimaticosDTO obtenerClima() {


        String url = String.format(
                "%s/current.json?key=%s&q=%s",
                properties.getBaseUrl(),
                properties.getApiKey(),
                properties.getLocation()
        );

        return restTemplate.getForObject(url, DatosClimaticosDTO.class);
    }
}
