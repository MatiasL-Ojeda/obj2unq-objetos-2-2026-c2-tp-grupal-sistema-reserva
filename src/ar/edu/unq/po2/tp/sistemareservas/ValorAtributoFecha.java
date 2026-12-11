package ar.edu.unq.po2.tp.sistemareservas;

import java.time.LocalDate;

public class ValorAtributoFecha implements ValorAtributo{
    private final LocalDate valor;

    public ValorAtributoFecha(LocalDate valor) {
        this.valor = valor;
    }

    @Override
    public boolean esCompatibleCon(TipoAtributo tipo) {
        return tipo.validarFecha(valor);
    }

    @Override
    public Object valorDelAtributo() {
        return valor;
    }
}
