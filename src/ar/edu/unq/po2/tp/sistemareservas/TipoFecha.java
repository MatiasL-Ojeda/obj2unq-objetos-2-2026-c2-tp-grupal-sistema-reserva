package ar.edu.unq.po2.tp.sistemareservas;

import java.time.LocalDate;

public class TipoFecha extends  TipoAtributo{
    @Override
    public boolean validarFecha(LocalDate valor){return true;}
}
