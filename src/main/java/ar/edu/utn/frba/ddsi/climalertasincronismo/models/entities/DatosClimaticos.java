package ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities;

import lombok.Data;
import lombok.Getter;

import java.time.format.DateTimeFormatter;

@Data
@Getter
public class DatosClimaticos {
    private final String ubicacion;
    private final double temperatura;
    private final int humedad;
    private final int probabilidadDeLluvia;
    private final String ultimaActualizacion;


    public DatosClimaticos(String ubicacion, double temperatura, int humedad, int probabilidadDeLluvia, String ultimaActualizacion) {
        this.ubicacion = ubicacion;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.probabilidadDeLluvia = probabilidadDeLluvia;
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public Boolean estaEnAlerta(){
        return temperatura > 35 && humedad > 60;
    }

}
