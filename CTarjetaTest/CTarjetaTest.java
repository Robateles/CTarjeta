import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


public class CTarjetaTest {


    @Test
    public void testIngresarNegativo() {
        CTarjeta c = new CTarjeta();
        assertEquals(1, c.recargar(-50));
        assertEquals(0, c.saldo);
    }


    @Test
    public void testIngresarCorrecto() {
        CTarjeta c = new CTarjeta();
        assertEquals(0, c.recargar(100));
        assertEquals(100, c.saldo);
    }


    @Test
    public void testPagarCorrecto() {
        CTarjeta c = new CTarjeta();
        c.recargar(100);
        c.recargar(200);
        assertEquals(300, c.saldo);
    }

}