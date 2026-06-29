package ar.edu.utn.frba.ddsi.climalertasincronismo.services.impl;

import ar.edu.utn.frba.ddsi.climalertasincronismo.models.entities.Notificacion;
import ar.edu.utn.frba.ddsi.climalertasincronismo.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender emailSender;

    public EmailServiceImpl(JavaMailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void enviarMensaje(String to, Notificacion notificacion) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setFrom("noreply@baeldung.com");
        mensaje.setTo(to);
        mensaje.setSubject(notificacion.getAsunto());
        mensaje.setText(notificacion.getCuerpo());
        emailSender.send(mensaje);
    }
}