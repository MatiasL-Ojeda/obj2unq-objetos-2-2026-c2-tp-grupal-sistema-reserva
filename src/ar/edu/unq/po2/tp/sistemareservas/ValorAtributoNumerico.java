package ar.edu.unq.po2.tp.sistemareservas;

public class ValorAtributoNumerico implements ValorAtributo{
    private final Number valor;

    public ValorAtributoNumerico(Number valor) {
        this.valor = valor;
    }

    @Override
    public boolean esCompatibleCon(TipoAtributo tipo) {
        return tipo.validarNumero(valor);
    }

    @Override
    public Object valorDelAtributo() {
        return valor;
    }
}
