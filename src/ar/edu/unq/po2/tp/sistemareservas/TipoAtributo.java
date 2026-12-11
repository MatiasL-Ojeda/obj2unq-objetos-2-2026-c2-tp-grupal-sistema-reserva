package ar.edu.unq.po2.tp.sistemareservas;

import java.time.LocalDate;

/*
    Un enumerativo que me permite darle un tipo a los atributos dinamicos y si a futuro se
    agregan mas solo hay que agregarlos y definir la clase
 */
public abstract class TipoAtributo {
    public boolean validarTexto(String valor){return false;}
    public boolean validarNumero(Number valor){return false;}
    public boolean validarBooleano(Boolean valor){return false;}
    public boolean validarFecha(LocalDate valor){return false;}
}

