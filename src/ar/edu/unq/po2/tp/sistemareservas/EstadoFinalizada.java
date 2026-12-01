package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.FINALIZADA;

public class EstadoFinalizada extends EstadoReserva {
    private final TipoEstadoReserva tipo = FINALIZADA;
    @Override
    public TipoEstadoReserva getTipo(){return tipo;}
}
