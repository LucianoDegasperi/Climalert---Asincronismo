package ar.edu.utn.frba.ddsi.climalertasincronismo.dtos.datosClimaticos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UbicacionDTO(
        @JsonProperty("name")
        String ciudad
){}
