package ar.edu.unq.po2.tp.sistemareservas;
/*
    Los atributos dinamicos deben tener nombre, si es obligatorio y su tipo
    por lo que cree esta clase que representa al atributo dinamico
*/
/*
    Los atributos dinamicos deben tener nombre, si es obligatorio y su tipo
    por lo que cree esta clase que representa al atributo dinamico
*/
public class AtributoDinamico {
    private final String nombre;
    private final boolean obligatorio;
    private final TipoAtributo tipo;
    private ValorAtributo valor;

    public AtributoDinamico(String nombre, boolean obligatorio, TipoAtributo tipo) {
        this.nombre = validarNombre(nombre);
        this.obligatorio = obligatorio;
        this.tipo = validarTipo(tipo);
    }
    private String validarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del atributo no puede ser nulo o vacío");
        }
        return nombre;
    }

    private TipoAtributo validarTipo(TipoAtributo tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo del atributo no puede ser nulo");
        }
        return tipo;
    }
    public void asignarValor(ValorAtributo nuevoValor) {
        if (nuevoValor != null && !nuevoValor.esCompatibleCon(tipo)) {
            throw new IllegalArgumentException(
                    "El valor no coincide con el tipo del atributo " + nombre
            );
        }
        this.valor = nuevoValor;
    }

    public boolean esValido() {
        if (obligatorio && valor == null) {
            return false;
        }
        return valor == null || valor.esCompatibleCon(tipo);
    }
}