package testUnit.TallerTest.test;

import org.junit.Test;
import testUnit.TallerTest.inventario;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class inventarioTest {
    @Test
    public void aumentarStock(){
        inventario inventario = new inventario();
        inventario.agregarStock(4);
        assertEquals(4,inventario.getStock());
    }

    @Test
    public void reducirStock(){
        inventario inventario = new inventario();
        inventario.agregarStock(10);
        inventario.reducirStock(2);
        assertEquals(8, inventario.getStock());
    }

    @Test
    public void reducirStockMayor(){
        inventario inventario = new inventario();
        inventario.agregarStock(5);
        assertThrows(IllegalArgumentException.class, () -> {
            inventario.reducirStock(8);
        } );
    }
}
