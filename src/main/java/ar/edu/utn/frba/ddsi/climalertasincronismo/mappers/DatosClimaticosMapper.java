package ar.edu.utn.frba.ddsi.climalertasincronismo.mappers;

import ar.edu.utn.frba.ddsi.climalertasincronismo.dtos.datosClimaticos.DatosClimaticosDTO;
import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.DatosClimaticos;
import org.springframework.stereotype.Component;

@Component
public class DatosClimaticosMapper {

    public DatosClimaticos mapToDatosClimaticosDominio(DatosClimaticosDTO datosClimaticosDTO){
        return new DatosClimaticos(
                datosClimaticosDTO.ubicacionDTO().ciudad(),
                datosClimaticosDTO.datosActualesDTO().temperatura(),
                datosClimaticosDTO.datosActualesDTO().humedad(),
                datosClimaticosDTO.datosActualesDTO().probabilidadDeLluvia(),
                datosClimaticosDTO.datosActualesDTO().ultimaActualizacion()
        );
    }

}
