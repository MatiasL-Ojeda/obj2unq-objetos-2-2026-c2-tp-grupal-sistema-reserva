package ar.edu.unq.po2.tp.sistemareservas;

public interface ObservadorEstadoReserva {
    void reservaCancelada(String direccionDestino);
    void reservaConfirmada(String direccionDestino);
    void reservaEnCheckin(String direccionDestino);
    void reservaEnCurso(String direccionDestino);
    void reservaFinalizada(String direccionDestino);
}
