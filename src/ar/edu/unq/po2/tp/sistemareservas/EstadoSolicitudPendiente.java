package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.SOLICITUD_PENDIENTE;

public class EstadoSolicitudPendiente extends EstadoReserva {
    private final TipoEstadoReserva tipo = SOLICITUD_PENDIENTE;
    @Override
    public void confirmar(Reserva r){
        r.setEstadoActual(new EstadoConfirmada());
    }
    @Override
    public void cancelar(Reserva r){
        r.setEstadoActual(new EstadoCancelada());
    }
    @Override
    public TipoEstadoReserva getTipo(){return tipo;}
}