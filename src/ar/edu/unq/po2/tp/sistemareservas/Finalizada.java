package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.FINALIZADA;

public class Finalizada extends Reserva{
    private final TipoEstadoReserva estadoActual = FINALIZADA;
    @Override
    public TipoEstadoReserva getEstadoActual(){return estadoActual;}
}
