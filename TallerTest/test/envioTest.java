package testUnit.TallerTest.test;

import org.junit.Test;
import testUnit.TallerTest.envio;

import static org.junit.Assert.assertEquals;

public class envioTest {
    @Test
    public void pedido3kg(){
        envio envio = new envio();
        assertEquals(10, envio.calcularCosto(3), 0.001);
    }

    @Test
    public void pedido10kg(){
        envio envio = new envio();
        assertEquals(25, envio.calcularCosto(10), 0.001);
    }

    @Test
    public void pedido25kg(){
        envio envio = new envio();
        assertEquals(50, envio.calcularCosto(25), 0.001);
    }
}
