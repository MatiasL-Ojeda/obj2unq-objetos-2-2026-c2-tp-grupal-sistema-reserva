package ar.edu.unq.po2.tp.sistemareservas;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CatalogoTest {

    private SistemasPerifericos perifericos;
    private ItemCatalogo itemCatalogo;
    private Reserva reserva;

    @BeforeEach
    void setUp() {
        perifericos = mock(SistemasPerifericos.class);
        itemCatalogo = mock(ItemCatalogo.class);
        reserva     = new Reserva(perifericos);
    }

    @Test
    void notificaCuandoCambiaElEstado() {
        EstadoReserva nuevoEstado = new EstadoConfirmada();

        reserva.setEstadoActual(nuevoEstado);

        verify(perifericos).notificar(any(EstadoSolicitudPendiente.class), same(nuevoEstado));
    }

    @Test
    void actualizaElEstadoDeLaReserva() {
        EstadoReserva nuevoEstado = new EstadoConfirmada();

        reserva.setEstadoActual(nuevoEstado);

        assertSame(nuevoEstado, reserva.getEstadoActual());
    }

    @Test
    void confirmaReservaActualizandoEstadoAConfirmada() {
        reserva.confirmarReserva();

        assertTrue(reserva.getEstadoActual().getTipo() == TipoEstadoReserva.CONFIRMADA);
        verify(perifericos).notificar(any(EstadoSolicitudPendiente.class), any(EstadoConfirmada.class));
    }

    @Test
    void agregaServicioCuandoEstadoEsSolicitudPendiente() {
        ItemCatalogo nuevoServicio = mock(ItemCatalogo.class);

        reserva.agregarServicicio(nuevoServicio);

        verify(itemCatalogo).addCatalogo(nuevoServicio);
    }

    @Test
    void lanzarExcepcionAlAgregarServicioEnEstadoConfirmada() {
        reserva.confirmarReserva();
        ItemCatalogo nuevoServicio = mock(ItemCatalogo.class);

        assertThrows(IllegalStateException.class, () -> reserva.agregarServicicio(nuevoServicio));
    }
}
