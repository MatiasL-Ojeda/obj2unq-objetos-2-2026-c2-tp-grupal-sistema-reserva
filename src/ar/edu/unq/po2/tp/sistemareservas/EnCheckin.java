package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.EN_CHECKIN;

public class EnCheckin extends Reserva{
    private final TipoEstadoReserva estadoActual = EN_CHECKIN;
    @Override
    public TipoEstadoReserva getEstadoActual(){return estadoActual;}
    @Override
    public void comenzar(Reserva r, Catalogo c){
        c.setReserva(new EnCurso());
    }
    @Override
    public void cancelar(Reserva r, Catalogo c){
        c.setReserva(new Cancelada());
    }
}
