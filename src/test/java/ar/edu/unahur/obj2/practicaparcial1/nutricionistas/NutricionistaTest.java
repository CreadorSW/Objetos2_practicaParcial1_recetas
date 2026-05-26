package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import static org.junit.jupiter.api.Assertions.*;

import ar.edu.unahur.obj2.practicaparcial1.TestBase;
import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import org.junit.jupiter.api.Test;

public class NutricionistaTest extends TestBase {

    @Test
    public void dadoClienteComeTuttiYNutricionistaConChiaYPalta_cuandoVisitaCliente_entoncesLaRecetaRecibidaEsLaEnsalada() {
        // Dado (inicializado en TestBase)

        // Cuando
        nutricionistaChiaPalta.visitarCliente(clienteComeTutti);

        // Entonces
        assertEquals(1, clienteComeTutti.getRecetasRecibidas().size());
        IReceta recetaRecibida = clienteComeTutti.getRecetasRecibidas().get(0);
        assertEquals("Ensalada", recetaRecibida.getNombre());
    }

    @Test
    public void dadoClienteComeTuttiYNutricionistaConChiaYPalta_cuandoVisitaCliente_LaRecetaRecibidaTieneElValorNutricionalBaseCorrecto() {
        // Dado (inicializado en TestBase)

        // Cuando
        nutricionistaChiaPalta.visitarCliente(clienteComeTutti);

        IReceta recetaRecibida = clienteComeTutti.getRecetasRecibidas().get(0);

        // ensalada base (150) + chía (490) + palta (160) = 800 calorías
        assertEquals(800, recetaRecibida.getValorNutricionalBase());
    }

    @Test
    public void dadoClienteComeTuttiYNutricionistaConFrutosSecos_cuandoVisitaCliente_entoncesLaRecetaRecibidaEsLaEnsalada() {
        // Dado (inicializado en TestBase)

        // Cuando
        nutricionistaFrutosSecos.visitarCliente(clienteComeTutti);

        // Entonces
        assertEquals(1, clienteComeTutti.getRecetasRecibidas().size());
        IReceta recetaRecibida = clienteComeTutti.getRecetasRecibidas().get(0);
        assertEquals("Ensalada", recetaRecibida.getNombre());
    }

    @Test
    public void dadoClienteComeTuttiYNutricionistaConFrutosSecos_cuandoVisitaCliente_LaRecetaRecibidaTieneElValorNutricionalBaseCorrecto() {
        // Dado (inicializado en TestBase)

        // Cuando
        nutricionistaFrutosSecos.visitarCliente(clienteComeTutti);

        IReceta recetaRecibida = clienteComeTutti.getRecetasRecibidas().get(0);

        // ensalada base (150) + frutos secos (594) = 744 calorías
        assertEquals(744, recetaRecibida.getValorNutricionalBase());
    }

    @Test
    public void dadoClienteComeTuttiYNutricionistaSinAdicionales_cuandoVisitaCliente_entoncesLaRecetaRecibidaEsLaEnsalada() {
        // Dado (inicializado en TestBase)

        // Cuando
        nutricionistaSinAdicionales.visitarCliente(clienteComeTutti);

        // Entonces
        assertEquals(1, clienteComeTutti.getRecetasRecibidas().size());
        IReceta recetaRecibida = clienteComeTutti.getRecetasRecibidas().get(0);
        assertEquals("Ensalada", recetaRecibida.getNombre());
    }

    @Test
    public void dadoClienteComeTuttiYNutricionistaSinAdicionales_cuandoVisitaCliente_LaRecetaRecibidaTieneElValorNutricionalBaseCorrecto() {
        // Dado (inicializado en TestBase)

        // Cuando
        nutricionistaSinAdicionales.visitarCliente(clienteComeTutti);

        IReceta recetaRecibida = clienteComeTutti.getRecetasRecibidas().get(0);

        // ensalada base (150) sin adicionales = 150 calorías
        assertEquals(150, recetaRecibida.getValorNutricionalBase());
    }

    @Test
    public void dadoClienteTradicionalYNutricionistaSinRecetasTradicionales_cuandoVisitaCliente_entoncesGeneraRecetaDeEmergencia() {
        // Dado (inicializado en TestBase)

        // Cuando
        nutricionistaSinRecetasTradicionales.visitarCliente(clienteTradicional);

        // Entonces
        assertEquals(1, clienteTradicional.getRecetasRecibidas().size());
        IReceta recetaRecibida = clienteTradicional
            .getRecetasRecibidas()
            .get(0);

        // Receta de emergencia: batido mágico, autor: "Dr. Emergencia", calorias: 2000, tradición: 0
        assertEquals("batido mágico", recetaRecibida.getNombre());
        assertEquals("Dr. Emergencia", recetaRecibida.getAutor());
        assertEquals(2000, recetaRecibida.getValorNutricionalBase());
        assertEquals(0, recetaRecibida.getAniosDeTradicion());
    }
}
