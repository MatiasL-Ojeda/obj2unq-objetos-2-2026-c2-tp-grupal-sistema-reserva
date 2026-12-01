package ar.edu.unq.po2.tp.sistemareservas;

// interfaz la cual deben implementar los subsistemas.
public abstract class Subsistemas {
    MailSender remitente;

    Boolean SonDistintos (EstadoReserva re1, EstadoReserva re2) { return re1 != re2; }
    public void upDate(String direccionDestino, EstadoReserva estadoAnterior, EstadoReserva nuevoEstado){}
}
