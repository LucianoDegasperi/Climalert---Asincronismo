package ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
public class Notificacion {
    private LocalDateTime fechaDeEnvio = LocalDateTime.now();
    private String asunto;
    private String cuerpo;
    private DatosClimaticos datosClimaticos;

    public Notificacion(DatosClimaticos datosClimaticos){
        this.datosClimaticos = datosClimaticos;
    }

    public void setAsunto(){
        this.asunto = "Alerta meteorológica - " + datosClimaticos.getUbicacion();
    }

    public void setCuerpo(){
        this.cuerpo = "Se registra una temperatura de " + datosClimaticos.getTemperatura()
                + "°C, una humedad del " + datosClimaticos.getHumedad() + "% y una probabilidad de lluvia de "
                + datosClimaticos.getProbabilidadDeLluvia() + "%. Registrado en la fecha "
                + datosClimaticos.getUltimaActualizacion();
    }


}
