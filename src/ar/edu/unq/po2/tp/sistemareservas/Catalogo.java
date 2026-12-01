package ar.edu.unq.po2.tp.sistemareservas;

import java.util.LinkedList;
import java.util.List;

public class Catalogo {
    private final List<ItemCatalogo> items = new LinkedList<>() {
    }; // El catálogo de los servicios elegidos por el cliente.
    public void agregarServicicio(ItemCatalogo servicioAAgregar){
        if (servicioAAgregar == null){
            throw new IllegalArgumentException("No se puede agregar un item nulo.");
        }
        if (items.stream().anyMatch(itemCatalogo -> itemCatalogo.getCodigo() == servicioAAgregar.getCodigo())){//Puedo comparar porque son ints
            throw new IllegalArgumentException("Ese servicio ya se encuentra en el catalogo");
        }
        else {
            items.add(servicioAAgregar);
        }
    }
    public void eliminarServicioPorCodigo(int codigo){
        items.removeIf(itemCatalogo -> itemCatalogo.getCodigo() == codigo);
    }
}
