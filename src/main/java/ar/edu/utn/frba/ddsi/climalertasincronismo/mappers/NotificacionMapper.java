package ar.edu.utn.frba.ddsi.climalertasincronismo.mappers;

import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.DatosClimaticos;
import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.Notificacion;
import org.springframework.stereotype.Component;

@Component
public class NotificacionMapper {

    public Notificacion mapToNotificacion(DatosClimaticos datosClimaticos){
        Notificacion notificacion = new Notificacion(datosClimaticos);
        notificacion.setAsunto();
        notificacion.setCuerpo();
        return notificacion;
    }

}
