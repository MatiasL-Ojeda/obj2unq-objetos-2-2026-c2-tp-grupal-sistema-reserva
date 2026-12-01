package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.CANCELADA;

public class EstadoCancelada extends EstadoReserva {
    private final TipoEstadoReserva tipo = CANCELADA;
    @Override
    public TipoEstadoReserva getTipo(){return tipo;}
}
