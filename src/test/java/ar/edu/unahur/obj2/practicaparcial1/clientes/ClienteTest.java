package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.TestBase;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest extends TestBase {

    @Test
    public void testClienteComeTuttiLeGustaCualquierReceta() {
        assertTrue(clienteComeTutti.leGusta(ensalada));
        assertTrue(clienteComeTutti.leGusta(asado));
        assertTrue(clienteComeTutti.leGusta(guisoTradicional));
    }

    @Test
    public void testClienteAltoValorNutricional() {
        assertFalse(clienteAltoValor.leGusta(ensalada)); // 150 calories <= 300
        assertTrue(clienteAltoValor.leGusta(asado));     // 800 calories > 300
        assertTrue(clienteAltoValor.leGusta(guisoTradicional)); // 500 calories > 300
    }

    @Test
    public void testClienteTradicional() {
        assertFalse(clienteTradicional.leGusta(ensalada)); // 2 years < 20
        assertFalse(clienteTradicional.leGusta(asado));    // 10 years < 20
        assertTrue(clienteTradicional.leGusta(guisoTradicional)); // 25 years >= 20
    }
}
