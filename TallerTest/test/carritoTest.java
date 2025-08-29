package testUnit.TallerTest.test;

import org.junit.Test;
import testUnit.TallerTest.carrito;

import static org.junit.Assert.*;

public class carritoTest {

    @Test
    public void carritoVacio(){
        carrito carrito = new carrito();
        assertTrue(carrito.estaVacio());
    }

    @Test
    public void dejaDeEstarVacio(){
        carrito carrito = new carrito();
        carrito.agregarProducto("arroz");
        assertFalse(carrito.estaVacio());
    }

    @Test
    public void variosProductos(){
        carrito carrito = new carrito();
        carrito.agregarProducto("zapatos");
        carrito.agregarProducto("medias");
        carrito.agregarProducto("bolso");
        carrito.agregarProducto("camisa");
        assertEquals(4,carrito.getCantidadProductos());
    }
}
