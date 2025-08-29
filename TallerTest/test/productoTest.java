package testUnit.TallerTest.test;

import org.junit.Test;
import testUnit.TallerTest.producto;

import static org.junit.Assert.assertEquals;

public class productoTest {

    @Test
    public void testPrecio1(){
        producto producto = new producto("pantalon", 20000,0);
        assertEquals(20000, producto.calcularPrecioFinal(),  0.001);
    }
    @Test
    public void testPrecio2(){
        producto producto = new producto("celular", 40000,0.10);
        assertEquals(36000, producto.calcularPrecioFinal(),  0.001);
    }

    @Test
    public void testPrecio3(){
        producto producto = new producto("camisa", 10000,0.50);
        assertEquals(5000, producto.calcularPrecioFinal(),  0.001);
    }
}
