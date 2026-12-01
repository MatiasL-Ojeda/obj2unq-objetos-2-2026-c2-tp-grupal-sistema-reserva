package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.EN_CHECKIN;

public class EstadoEnCheckin extends EstadoReserva {
    private final TipoEstadoReserva tipo = EN_CHECKIN;
    @Override
    public TipoEstadoReserva getTipo(){return tipo;}
    @Override
    public void comenzar(Reserva r){
        r.setEstadoActual(new EstadoEnCurso());
    }
    @Override
    public void cancelar(Reserva r){
        r.setEstadoActual(new EstadoCancelada());
    }
}
