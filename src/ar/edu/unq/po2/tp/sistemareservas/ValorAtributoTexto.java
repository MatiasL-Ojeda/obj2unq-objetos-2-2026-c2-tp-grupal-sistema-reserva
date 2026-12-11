package ar.edu.unq.po2.tp.sistemareservas;

public class ValorAtributoTexto implements ValorAtributo{
    private final String valor;

    public ValorAtributoTexto(String valor) {
        this.valor = valor;
    }

    @Override
    public boolean esCompatibleCon(TipoAtributo tipo) {
        return tipo.validarTexto(valor);
    }

    @Override
    public Object valorDelAtributo() {
        return valor;
    }
}
