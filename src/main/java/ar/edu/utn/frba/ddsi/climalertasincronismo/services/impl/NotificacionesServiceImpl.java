package ar.edu.utn.frba.ddsi.climalertasincronismo.services.impl;

import ar.edu.utn.frba.ddsi.climalertasincronismo.events.AlertaEvent;
import ar.edu.utn.frba.ddsi.climalertasincronismo.mappers.NotificacionMapper;
import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.Notificacion;
import ar.edu.utn.frba.ddsi.climalertasincronismo.services.EmailService;
import ar.edu.utn.frba.ddsi.climalertasincronismo.services.NotificacionesService;
import org.springframework.context.ApplicationListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificacionesServiceImpl implements NotificacionesService, ApplicationListener<AlertaEvent> {

    private final NotificacionMapper notificacionMapper;
    private final EmailService emailService;
    private List<String> mailsRemitentes= List.of("admin@clima.com", "meteorologia@clima.com", "emergencias@clima.com");

    public NotificacionesServiceImpl(NotificacionMapper notificacionMapper, EmailService emailService) {
        this.notificacionMapper = notificacionMapper;
        this.emailService = emailService;
    }

    @Async
    @Override
    public void onApplicationEvent(AlertaEvent alertaEvent) {

        Notificacion notificacion = notificacionMapper.mapToNotificacion(alertaEvent.getDatosClimaticos());

        mailsRemitentes.forEach(remitente -> emailService.enviarMensaje(remitente, notificacion));
    }


}
