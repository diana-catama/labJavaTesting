package testUnit.TallerTest;

import java.util.ArrayList;

public class carrito {

    private ArrayList<String> productos = new ArrayList<>();

    public void agregarProducto(String producto){
        productos.add(producto);
    }

    public boolean estaVacio(){
        return productos.isEmpty();
    }

    public int getCantidadProductos(){
        return productos.size();
    }
}
