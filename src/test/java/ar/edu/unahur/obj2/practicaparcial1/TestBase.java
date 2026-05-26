package ar.edu.unahur.obj2.practicaparcial1;

import ar.edu.unahur.obj2.practicaparcial1.clientes.*;
import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;
import org.junit.jupiter.api.BeforeEach;

public class TestBase {

    protected Receta ensalada;
    protected Receta asado;
    protected Receta guisoTradicional;

    protected Cliente clienteComeTutti;
    protected Cliente clienteAltoValor;
    protected Cliente clienteTradicional;

    @BeforeEach
    public void setUp() {
        // Inicialización de recetas
        ensalada = new Receta("Ensalada", "Chef Sol", 150, 2);
        asado = new Receta("Asado de berenjena", "Gato Dumas", 800, 10);
        guisoTradicional = new Receta("Guiso de lentejas", "Francis Mallmann", 500, 25);

        // Inicialización de clientes
        clienteComeTutti = new Cliente(12345678, new ComeTuttiStrategy());
        clienteAltoValor = new Cliente(87654321, new AltoValorNutricionalStrategy(300));
        clienteTradicional = new Cliente(44332211, new RecetaTradicionalStrategy());
    }
}
