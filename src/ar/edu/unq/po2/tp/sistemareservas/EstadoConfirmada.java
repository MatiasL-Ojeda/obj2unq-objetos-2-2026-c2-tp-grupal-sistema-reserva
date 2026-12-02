package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.CONFIRMADA;

public class EstadoConfirmada extends EstadoReserva {
    private final TipoEstadoReserva tipo = CONFIRMADA;
    @Override
    public TipoEstadoReserva getTipo(){return tipo;}
    @Override
    public void checkear(Reserva r) {
        r.setEstadoActual(new EstadoEnCheckin());
    }

    @Override
    public void cancelar(Reserva r){

        r.setEstadoActual(new EstadoCancelada());
    }
}
