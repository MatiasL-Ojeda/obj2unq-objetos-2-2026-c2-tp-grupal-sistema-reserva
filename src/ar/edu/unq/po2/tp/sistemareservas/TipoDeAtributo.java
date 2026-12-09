package ar.edu.unq.po2.tp.sistemareservas;
/*
    Un enumerativo que me permite darle un tipo a los atributos dinamicos y si a futuro se
    agregan mas solo hay que agregarlos y definir la clase
 */
public enum TipoDeAtributo {
    TEXTO,
    NUMERICO,       // O Double.class según prefieras
    FECHA,
    BOOLEANO,
    TRANSPORTE;
}
