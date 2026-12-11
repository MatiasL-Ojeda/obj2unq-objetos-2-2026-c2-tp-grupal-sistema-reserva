package ar.edu.unq.po2.tp.sistemareservas;

// interfaz la cual deben implementar los subsistemas.
public abstract class Subsistema {
    MailSender remitente;
    public Subsistema(MailSender remitente){
        this.remitente = remitente;
    }
    public void reservaCancelada (String direccionDestino){}
    public void reservaConfirmada(String direccionDestino){}
    public void reservaEnCheckin (String direccionDestino){}
    public void reservaEnCurso   (String direccionDestino){}
    public void reservaFinalizada(String direccionDestino){}
}
