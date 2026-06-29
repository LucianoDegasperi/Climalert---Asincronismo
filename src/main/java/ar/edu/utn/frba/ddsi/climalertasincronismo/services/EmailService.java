package ar.edu.utn.frba.ddsi.climalertasincronismo.services;

import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.Notificacion;

public interface EmailService {
    public void enviarMensaje(String to, Notificacion notificacion);
}
