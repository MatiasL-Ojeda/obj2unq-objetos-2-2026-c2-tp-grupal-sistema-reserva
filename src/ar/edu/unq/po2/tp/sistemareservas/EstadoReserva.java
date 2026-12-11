package ar.edu.unq.po2.tp.sistemareservas;

public abstract class EstadoReserva{
    public void confirmar(Reserva r){
        throw new OperacionReservaInvalidaException("No se puede realizar esa accion en este momento.");
    }
    public void checkear(Reserva r){
        throw new OperacionReservaInvalidaException("No se puede realizar esa accion en este momento.");
    }
    public void comenzar(Reserva r){
        throw new OperacionReservaInvalidaException("No se puede realizar esa accion en este momento.");
    }
    public void finalizar(Reserva r){
        throw new OperacionReservaInvalidaException("No se puede realizar esa accion en este momento.");
    }
    public void cancelar(Reserva r){
        throw new OperacionReservaInvalidaException("No se puede realizar esa accion en este momento.");
    }
    public void agregarServicio(Reserva reserva, ItemCatalogo item){
        throw new OperacionReservaInvalidaException("No se puede realizar esa accion en este momento.");
    }
    public abstract void notificarSubsistema(ObservadorEstadoReserva subsistema, String mail);
}
