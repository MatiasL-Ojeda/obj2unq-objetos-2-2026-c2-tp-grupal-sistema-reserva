package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class NotificadorEmailTest {

    private MailSender remitente;
    private NotificadorEmail notificador;
    private Object adjunto;

    @BeforeEach
    void setUp() {
        remitente   = mock(MailSender.class);
        adjunto     = new Object();
        notificador = new NotificadorEmail(remitente, adjunto);
    }

    @Test
    void enviaMailCuandoLaReservaEsConfirmada() {
        notificador.upDate("cliente@gmail.com",
                            new EstadoSolicitudPendiente(),
                            new EstadoConfirmada());

        verify(remitente).enviarMail(eq("cliente@gmail.com"),
                                     eq("Su reserva fue confirmada"),
                                     anyString(),
                                     same(adjunto));
    }

    @Test
    void enviaMailCuandoLaReservaEstaEnCurso() {
        notificador.upDate("cliente@gmail.com",
                            new EstadoConfirmada(),
                            new EstadoEnCurso());

        verify(remitente).enviarMail(eq("cliente@gmail.com"),
                                     eq("Reserva en curso"),
                                     anyString(),
                                     same(adjunto));
    }

    @Test
    void enviaMailCuandoLaReservaFinaliza() {
        notificador.upDate("cliente@gmail.com",
                            new EstadoEnCurso(),
                            new EstadoFinalizada());

        verify(remitente).enviarMail(eq("cliente@gmail.com"),
                                     eq("Finalización de reserva"),
                                     anyString(),
                                     same(adjunto));
    }

    @Test
    void noEnviaMailCuandoLaReservaEsCancelada() {
        notificador.upDate("cliente@gmail.com",
                            new EstadoConfirmada(),
                            new EstadoCancelada());

        verifyNoInteractions(remitente);
    }

    @Test
    void noEnviaMailCuandoLosEstadosSonElMismoObjeto() {
        EstadoReserva estado = new EstadoConfirmada();

        notificador.upDate("cliente@gmail.com", estado, estado);

        verifyNoInteractions(remitente);
    }
}