package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.EN_CURSO;

public class EstadoEnCurso extends EstadoReserva {
    private final TipoEstadoReserva tipo = EN_CURSO;
    @Override
    public TipoEstadoReserva getTipo(){return tipo;}
    @Override
    public void finalizar(Reserva r){
        r.setEstadoActual(new EstadoFinalizada());
    }
    @Override
    public void cancelar(Reserva r){
        r.setEstadoActual(new EstadoCancelada());
    }
}
