package ar.edu.utn.frba.ddsi.climalertasincronismo.events;

import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.DatosClimaticos;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

public class AlertaEvent extends ApplicationEvent {

    @Getter
    private DatosClimaticos datosClimaticos;

    public AlertaEvent(Object source, DatosClimaticos datosClimaticos) {
        super(source);
        this.datosClimaticos = datosClimaticos;
    }

}
