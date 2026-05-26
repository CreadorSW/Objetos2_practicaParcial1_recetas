package ar.edu.unahur.obj2.practicaparcial1.recetas;

import ar.edu.unahur.obj2.practicaparcial1.TestBase;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RecetaTest extends TestBase {

    @Test
    public void testPropiedadesBaseDeReceta() {
        assertEquals("Ensalada", ensalada.getNombre());
        assertEquals("Chef Sol", ensalada.getAutor());
        assertEquals(150, ensalada.getValorNutricionalBase());
        assertEquals(2, ensalada.getAniosDeTradicion());
    }
}
