package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class NotificadorEmailTest {

    private MailSender remitente;
    private NotificadorEmail notificador;
    private Object adjunto;
    private String direccionDestino = "cliente@gmail.com";
    @BeforeEach
    void setUp() {
        remitente   = mock(MailSender.class);
        adjunto     = new Object();
        notificador = new NotificadorEmail(remitente, adjunto);

    }

    @Test
    void enviaMailCuandoLaReservaEsConfirmada() {

        //Notificamos utilizando el mail
        notificador.reservaConfirmada(direccionDestino);
        //Hacemos la verificacion
        verify(remitente).enviarMail(
                direccionDestino,
                "Su reserva fue confirmada",
                "Usted ha confirmado su reserva, lo estaremos esperando.",
                adjunto
        );

    }

    @Test
    void enviaMailCuandoLaReservaEstaEnCurso() {
        //Notificamos utilizando el mail
        notificador.reservaEnCurso(direccionDestino);

        //Hacemos la verificacion
        verify(remitente).enviarMail(
                direccionDestino,
                "Reserva en curso",
                "Esperamos que este disfrutando de su reserva.",
                adjunto
        );
    }

    @Test
    void enviaMailCuandoLaReservaFinaliza() {
        //Notificamos utilizando el mail
        notificador.reservaFinalizada(direccionDestino);

        //Hacemos la verificacion
        verify(remitente).enviarMail(
                direccionDestino,
                "Finalización de reserva",
                "Gracias por reservar con nosotros, lo esperamos nuevamente.",
                adjunto
        );
    }
}