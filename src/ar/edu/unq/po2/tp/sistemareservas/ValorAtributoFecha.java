package ar.edu.unq.po2.tp.sistemareservas;

import java.time.LocalDate;

public class ValorAtributoFecha extends ValorAtributo {
    private LocalDate fecha;

    public ValorAtributoFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public boolean esAdmitidoPor(TipoDeAtributo tda) {
        return tda.admiteFecha(this);
    }

    @Override
    public boolean estaVacio() {
        return fecha == null;
    }
}
