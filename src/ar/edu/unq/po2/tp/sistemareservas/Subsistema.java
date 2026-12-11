package ar.edu.unq.po2.tp.sistemareservas;

// interfaz la cual deben implementar los subsistemas.
public abstract class Subsistema implements ObservadorEstadoReserva {
    MailSender remitente;
    public Subsistema(MailSender remitente){
        this.remitente = remitente;
    }
    Boolean SonDistintos (EstadoReserva re1, EstadoReserva re2) { return re1 != re2; }
    public void upDate(String direccionDestino, EstadoReserva estadoAnterior, EstadoReserva nuevoEstado){}
    public boolean esValido(EstadoReserva estadoAnterior, EstadoReserva estadoNuevo){
        return estadoAnterior.equals(estadoNuevo);
    }
    public void reservaCancelada (String direccionDestino){}
    public void reservaConfirmada(String direccionDestino){}
    public void reservaEnCheckin (String direccionDestino){}
    public void reservaEnCurso   (String direccionDestino){}
    public void reservaFinalizada(String direccionDestino){}

}
