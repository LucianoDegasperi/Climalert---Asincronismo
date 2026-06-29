package ar.edu.utn.frba.ddsi.climalertasincronismo.dtos.datosClimaticos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DatosActualesDTO(
        @JsonProperty("temp_c")
        double temperatura,
        @JsonProperty("humidity")
        int humedad,
        @JsonProperty("last_updated")
        String ultimaActualizacion,
        @JsonProperty("chance_of_rain")
        int probabilidadDeLluvia
) {}
