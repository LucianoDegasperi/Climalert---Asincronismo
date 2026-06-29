package ar.edu.utn.frba.ddsi.climalertasincronismo.events;

import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.DatosClimaticos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class AlertaEventPublisher {

    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    public void publicarAlertaEvent(DatosClimaticos datosClimaticos) {
        System.out.println("Publicando  custom event. ");
        AlertaEvent alertaEvent = new AlertaEvent(this, datosClimaticos);
        applicationEventPublisher.publishEvent(alertaEvent);
    }


}
