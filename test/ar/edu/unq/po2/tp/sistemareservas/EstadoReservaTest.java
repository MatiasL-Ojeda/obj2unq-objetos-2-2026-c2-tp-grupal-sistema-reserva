package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EstadoReservaTest {

    private Reserva mockReserva;
    private ItemCatalogo mockItemCatalogoCliente;
    private ItemCatalogo mockServicio;

    @BeforeEach
    void setUp() {
        mockReserva = mock(Reserva.class);
        mockItemCatalogoCliente = mock(ItemCatalogo.class);
        mockServicio = mock(ItemCatalogo.class);
    }

    @Test
    void reservaBaseLanzaExcepcionesEnTodosSusMetodos() {
        EstadoReserva base = new EstadoCancelada() {};

        assertThrows(IllegalStateException.class, () -> base.confirmar(mockReserva));
        assertThrows(IllegalStateException.class, () -> base.checkear(mockReserva));
        assertThrows(IllegalStateException.class, () -> base.comenzar(mockReserva));
        assertThrows(IllegalStateException.class, () -> base.finalizar(mockReserva));
        assertThrows(IllegalStateException.class, () -> base.cancelar(mockReserva));
    }

    @Test
    void solicitudPendienteTransicionesValidas() {
        EstadoSolicitudPendiente sp = new EstadoSolicitudPendiente();

        sp.confirmar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoConfirmada.class));

        sp.cancelar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoCancelada.class));

        verify(mockItemCatalogoCliente).addCatalogo(mockServicio);
    }

    @Test
    void solicitudPendienteTransicionesInvalidas() {
        EstadoSolicitudPendiente sp = new EstadoSolicitudPendiente();

        assertThrows(IllegalStateException.class, () -> sp.checkear(mockReserva));
        assertThrows(IllegalStateException.class, () -> sp.comenzar(mockReserva));
        assertThrows(IllegalStateException.class, () -> sp.finalizar(mockReserva));
    }

    @Test
    void confirmadaTransicionesValidas() {
        EstadoConfirmada c = new EstadoConfirmada();

        c.checkear(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoEnCheckin.class));

        c.cancelar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoCancelada.class));
    }

    @Test
    void confirmadaTransicionesInvalidas() {
        EstadoConfirmada c = new EstadoConfirmada();

        assertThrows(IllegalStateException.class, () -> c.confirmar(mockReserva));
        assertThrows(IllegalStateException.class, () -> c.comenzar(mockReserva));
        assertThrows(IllegalStateException.class, () -> c.finalizar(mockReserva));
    }

    @Test
    void enCheckinTransicionesValidas() {
        EstadoEnCheckin ec = new EstadoEnCheckin();

        ec.comenzar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoEnCurso.class));

        ec.cancelar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoCancelada.class));
    }

    @Test
    void enCheckinTransicionesInvalidas() {
        EstadoEnCheckin ec = new EstadoEnCheckin();

        assertThrows(IllegalStateException.class, () -> ec.confirmar(mockReserva));
        assertThrows(IllegalStateException.class, () -> ec.checkear(mockReserva));
        assertThrows(IllegalStateException.class, () -> ec.finalizar(mockReserva));
    }

    @Test
    void enCursoTransicionesValidas() {
        EstadoEnCurso ec = new EstadoEnCurso();

        ec.finalizar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoFinalizada.class));

        ec.cancelar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoCancelada.class));
    }

    @Test
    void enCursoTransicionesInvalidas() {
        EstadoEnCurso ec = new EstadoEnCurso();

        assertThrows(IllegalStateException.class, () -> ec.confirmar(mockReserva));
        assertThrows(IllegalStateException.class, () -> ec.checkear(mockReserva));
        assertThrows(IllegalStateException.class, () -> ec.comenzar(mockReserva));
    }

    @Test
    void finalizadaTransicionesInvalidas() {
        EstadoFinalizada f = new EstadoFinalizada();

        assertThrows(IllegalStateException.class, () -> f.confirmar(mockReserva));
        assertThrows(IllegalStateException.class, () -> f.checkear(mockReserva));
        assertThrows(IllegalStateException.class, () -> f.comenzar(mockReserva));
        assertThrows(IllegalStateException.class, () -> f.finalizar(mockReserva));
        assertThrows(IllegalStateException.class, () -> f.cancelar(mockReserva));
    }

    @Test
    void canceladaTransicionesInvalidas() {
        EstadoCancelada c = new EstadoCancelada();

        assertThrows(IllegalStateException.class, () -> c.confirmar(mockReserva));
        assertThrows(IllegalStateException.class, () -> c.checkear(mockReserva));
        assertThrows(IllegalStateException.class, () -> c.comenzar(mockReserva));
        assertThrows(IllegalStateException.class, () -> c.finalizar(mockReserva));
        assertThrows(IllegalStateException.class, () -> c.cancelar(mockReserva));
    }
}
