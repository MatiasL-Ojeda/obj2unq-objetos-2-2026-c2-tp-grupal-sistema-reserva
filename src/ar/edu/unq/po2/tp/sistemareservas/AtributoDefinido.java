package ar.edu.unq.po2.tp.sistemareservas;

public class AtributoDefinido {
    private AtributoDinamico ad;
    private ValorAtributo va;

    public AtributoDefinido(AtributoDinamico ad, ValorAtributo va) {
        this.ad = ad;
        this.va = va;
    }

    public boolean esValido() {
        // (a) Comprueba que si el atributo es obligatorio, entonces no este vacio
        if (ad.getObligatoriedad() && (va == null || va.estaVacio())) {
            return false;
        }
        // (b) Si tiene valor asignado, entonces el tipo y el valor deben ser consistentes.
        if (va != null) {
            return ad.admite(va);
        }
        // Si no es nada anterior, entonces debe ser no obligatorio y es verdadero automaticamente
        return true;
    }
}
