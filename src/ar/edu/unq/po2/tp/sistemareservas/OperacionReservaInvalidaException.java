package ar.edu.unq.po2.tp.sistemareservas;

public class OperacionReservaInvalidaException extends RuntimeException{
    public OperacionReservaInvalidaException(String mensaje){
        super(mensaje);
    }
}
