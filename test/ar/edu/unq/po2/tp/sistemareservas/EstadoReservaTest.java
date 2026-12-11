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

        assertThrows(OperacionReservaInvalidaException.class, () -> base.confirmar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> base.checkear(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> base.comenzar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> base.finalizar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> base.cancelar(mockReserva));
    }

    @Test
    void solicitudPendienteTransicionesValidas() {
        EstadoSolicitudPendiente sp = new EstadoSolicitudPendiente();

        sp.confirmar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoConfirmada.class));

        sp.cancelar(mockReserva);
        verify(mockReserva).setEstadoActual(any(EstadoCancelada.class));

    }

    @Test
    void solicitudPendienteTransicionesInvalidas() {
        EstadoSolicitudPendiente sp = new EstadoSolicitudPendiente();

        assertThrows(OperacionReservaInvalidaException.class, () -> sp.checkear(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> sp.comenzar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> sp.finalizar(mockReserva));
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

        assertThrows(OperacionReservaInvalidaException.class, () -> c.confirmar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> c.comenzar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> c.finalizar(mockReserva));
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

        assertThrows(OperacionReservaInvalidaException.class, () -> ec.confirmar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> ec.checkear(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> ec.finalizar(mockReserva));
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

        assertThrows(OperacionReservaInvalidaException.class, () -> ec.confirmar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> ec.checkear(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> ec.comenzar(mockReserva));
    }

    @Test
    void finalizadaTransicionesInvalidas() {
        EstadoFinalizada f = new EstadoFinalizada();

        assertThrows(OperacionReservaInvalidaException.class, () -> f.confirmar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> f.checkear(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> f.comenzar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> f.finalizar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> f.cancelar(mockReserva));
    }

    @Test
    void canceladaTransicionesInvalidas() {
        EstadoCancelada c = new EstadoCancelada();

        assertThrows(OperacionReservaInvalidaException.class, () -> c.confirmar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> c.checkear(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> c.comenzar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> c.finalizar(mockReserva));
        assertThrows(OperacionReservaInvalidaException.class, () -> c.cancelar(mockReserva));
    }
}
