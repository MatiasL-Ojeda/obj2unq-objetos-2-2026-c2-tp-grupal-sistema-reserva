package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.CANCELADA;

public class Cancelada extends Reserva{
    private final TipoEstadoReserva estadoActual = CANCELADA;
    @Override
    public TipoEstadoReserva getEstadoActual(){return estadoActual;}
}
