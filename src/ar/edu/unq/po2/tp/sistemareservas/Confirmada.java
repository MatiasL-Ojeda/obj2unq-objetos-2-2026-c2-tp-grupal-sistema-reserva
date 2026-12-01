package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.CONFIRMADA;

public class Confirmada extends Reserva{
    private final TipoEstadoReserva estadoActual = CONFIRMADA;
    @Override
    public TipoEstadoReserva getEstadoActual(){return estadoActual;}
    @Override
    public void checkear(Reserva r, Catalogo c) {
        c.setReserva(new EnCheckin());
    }

    @Override
    public void cancelar(Reserva r, Catalogo c){
        c.setReserva(new Cancelada());
    }
}
