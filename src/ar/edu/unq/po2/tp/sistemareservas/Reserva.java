package ar.edu.unq.po2.tp.sistemareservas;

public abstract class Reserva {
    public abstract TipoEstadoReserva getEstadoActual();
    public void confirmar(Reserva r, Catalogo c){
        throw new IllegalStateException("No se puede realizar esa accion en este momento.");
    }
    public void checkear(Reserva r , Catalogo c){
        throw new IllegalStateException("No se puede realizar esa accion en este momento.");
    }
    public void comenzar(Reserva r , Catalogo c){
        throw new IllegalStateException("No se puede realizar esa accion en este momento.");
    }
    public void finalizar(Reserva r, Catalogo c){
        throw new IllegalStateException("No se puede realizar esa accion en este momento.");
    }
    public void cancelar(Reserva r , Catalogo c){
        throw new IllegalStateException("No se puede realizar esa accion en este momento.");
    }
    //Solamente se puede agregar servicios cuando el estado es Solicitud Pendiente, cualquier otro arroja una excepcion.
    public void agregarServicio(ItemCatalogo itemCatalogoCliente, ItemCatalogo servicioAAgregar){
        throw new IllegalStateException("Ya no se puede agregar servicios");
    }
}
