package ar.edu.utn.frba.ddsi.climalertasincronismo.dtos.datosClimaticos;

import com.fasterxml.jackson.annotation.JsonProperty;

public record DatosClimaticosDTO(
        @JsonProperty("location")
        UbicacionDTO ubicacionDTO,
        @JsonProperty("current")
        DatosActualesDTO datosActualesDTO
){}
