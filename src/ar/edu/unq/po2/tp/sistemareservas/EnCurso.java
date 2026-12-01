package ar.edu.unq.po2.tp.sistemareservas;

import static ar.edu.unq.po2.tp.sistemareservas.TipoEstadoReserva.EN_CURSO;

public class EnCurso extends Reserva{
    private final TipoEstadoReserva estadoActual = EN_CURSO;
    @Override
    public TipoEstadoReserva getEstadoActual(){return estadoActual;}
    @Override
    public void finalizar(Reserva r, Catalogo c){
        c.setReserva(new Finalizada());
    }
    @Override
    public void cancelar(Reserva r, Catalogo c){
        c.setReserva(new Cancelada());
    }
}
