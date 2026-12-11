package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.isA;
import static org.mockito.Mockito.*;

class EstadoSolicitudPendienteTest {

    private Reserva reserva;

    private ItemCatalogo item;

    private EstadoSolicitudPendiente estado;

    @BeforeEach
    void setUp() {
        estado = new EstadoSolicitudPendiente();
        reserva = mock(Reserva.class);
    }

    @Test
    void confirmarCambiaEstadoAConfirmada() {
        estado.confirmar(reserva);

        verify(reserva).setEstadoActual(
                isA(EstadoConfirmada.class)
        );
    }

    @Test
    void cancelarCambiaEstadoACancelada() {
        estado.cancelar(reserva);

        verify(reserva).setEstadoActual(
                isA(EstadoCancelada.class)
        );
    }

    @Test
    void agregarServicioAgregaServicioALaReserva() {
        estado.agregarServicio(reserva, item);

        verify(reserva).agregarServicioConfirmado(item);
    }

}
