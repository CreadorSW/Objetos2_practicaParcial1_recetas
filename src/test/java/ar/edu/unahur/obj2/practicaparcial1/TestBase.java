package ar.edu.unahur.obj2.practicaparcial1;

import ar.edu.unahur.obj2.practicaparcial1.clientes.*;
import ar.edu.unahur.obj2.practicaparcial1.nutricionistas.AgregarChiaYPaltaStrategy;
import ar.edu.unahur.obj2.practicaparcial1.nutricionistas.AgregarFrutosSecosStrategy;
import ar.edu.unahur.obj2.practicaparcial1.nutricionistas.Nutricionista;
import ar.edu.unahur.obj2.practicaparcial1.nutricionistas.SinAdicionalesStrategy;
import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;

public class TestBase {

    protected Receta ensalada;
    protected Receta asadoVegetariano;
    protected Receta guisoTradicional;

    protected Cliente clienteComeTutti;
    protected Cliente clienteAltoValor;
    protected Cliente clienteTradicional;
    protected Cliente clientePremium;

    protected Nutricionista nutricionistaChiaPalta;
    protected Nutricionista nutricionistaFrutosSecos;
    protected Nutricionista nutricionistaSinAdicionales;
    protected Nutricionista nutricionistaSinRecetasTradicionales;

    @BeforeEach
    public void setUp() {
        // Inicialización de recetas
        ensalada = new Receta("Ensalada", "Chef Sol", 150, 2);
        asadoVegetariano = new Receta(
            "Asado de berenjena",
            "Gato Dumas",
            800,
            10
        );
        guisoTradicional = new Receta(
            "Guiso de lentejas",
            "Francis Mallmann",
            500,
            25
        );

        // Inicialización de clientes
        clienteComeTutti = new Cliente(25123456, new ComeTuttiStrategy());
        clienteAltoValor = new Cliente(
            31123456,
            new AltoValorNutricionalStrategy(300)
        );
        clienteTradicional = new Cliente(
            35123456,
            new RecetaTradicionalStrategy()
        );
        clientePremium = new Cliente(
            37123456,
            new PremiumStrategy(Set.of("Gato Dumas", "Francis Mallmann"))
        );

        // Inicialización de nutricionistas
        nutricionistaChiaPalta = new Nutricionista("Dr. Pérez", new AgregarChiaYPaltaStrategy());
        nutricionistaFrutosSecos = new Nutricionista("Dra. Gómez", new AgregarFrutosSecosStrategy());
        nutricionistaSinAdicionales = new Nutricionista("Dr. Sin", new SinAdicionalesStrategy());
        nutricionistaSinRecetasTradicionales = new Nutricionista("Dr. Emergencia", new SinAdicionalesStrategy());

        // Carga de recetas disponibles
        nutricionistaChiaPalta.agregarIReceta(ensalada);
        nutricionistaChiaPalta.agregarIReceta(asadoVegetariano);
        nutricionistaChiaPalta.agregarIReceta(guisoTradicional);

        nutricionistaFrutosSecos.agregarIReceta(ensalada);
        nutricionistaFrutosSecos.agregarIReceta(asadoVegetariano);
        nutricionistaFrutosSecos.agregarIReceta(guisoTradicional);

        nutricionistaSinAdicionales.agregarIReceta(ensalada);
        nutricionistaSinAdicionales.agregarIReceta(asadoVegetariano);
        nutricionistaSinAdicionales.agregarIReceta(guisoTradicional);

        nutricionistaSinRecetasTradicionales.agregarIReceta(ensalada);
        nutricionistaSinRecetasTradicionales.agregarIReceta(asadoVegetariano);
    }
}
