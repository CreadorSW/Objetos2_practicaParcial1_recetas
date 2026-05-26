package ar.edu.unahur.obj2.practicaparcial1.clientes;

import static org.junit.jupiter.api.Assertions.*;

import ar.edu.unahur.obj2.practicaparcial1.TestBase;
import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.recetas.RodajeasDePaltaDecorator;
import ar.edu.unahur.obj2.practicaparcial1.recetas.SemillasDeChiaDecorator;
import org.junit.jupiter.api.Test;

public class ClienteTest extends TestBase {

    @Test
    public void testClienteComeTuttiLeGustaCualquierReceta() {
        assertTrue(clienteComeTutti.leGusta(ensalada));
        assertTrue(clienteComeTutti.leGusta(asadoVegetariano));
        assertTrue(clienteComeTutti.leGusta(guisoTradicional));
    }

    @Test
    public void testClienteAltoValorNutricional() {
        assertFalse(clienteAltoValor.leGusta(ensalada)); // 150 calories <= 300
        assertTrue(clienteAltoValor.leGusta(asadoVegetariano)); // 800 calories > 300
        assertTrue(clienteAltoValor.leGusta(guisoTradicional)); // 500 calories > 300
    }

    @Test
    public void testClienteTradicional() {
        assertFalse(clienteTradicional.leGusta(ensalada)); // 2 years < 20
        assertFalse(clienteTradicional.leGusta(asadoVegetariano)); // 10 years < 20
        assertTrue(clienteTradicional.leGusta(guisoTradicional)); // 25 years >= 20
    }

    @Test
    public void dadoClienteConCriterioAltoValor_cuandoCambiaCriterioAComeTutti_entoncesLeGustaLaEnsalada() {
        // Dado (inicializado en TestBase con criterio AltoValor y rechaza la ensalada de 150 kcal)
        assertFalse(clienteAltoValor.leGusta(ensalada));

        // Cuando
        clienteAltoValor.setCriterio(new ComeTuttiStrategy());

        // Entonces
        assertTrue(clienteAltoValor.leGusta(ensalada));
    }

    @Test
    public void dadoClienteConRecetasRecibidas_cuandoSeCalculaElValorNutricionalTotal_entoncesLaSumaDeCaloriasEsLaCorrecta() {
        // Dado
        assertEquals(0, clienteComeTutti.getValorNutricionalTotal());

        // Cuando (recibe una ensalada base de 150 kcal y otra decorada con chía y palta de 800 kcal)
        clienteComeTutti.recibirReceta(ensalada); // 150 kcal
        
        IReceta ensaladaDecorada = new RodajeasDePaltaDecorator(new SemillasDeChiaDecorator(ensalada)); // 800 kcal
        clienteComeTutti.recibirReceta(ensaladaDecorada); // 800 kcal

        // Entonces
        assertEquals(2, clienteComeTutti.getRecetasRecibidas().size());
        assertEquals(950, clienteComeTutti.getValorNutricionalTotal()); // 150 + 800 = 950
    }

    @Test
    public void dadoClientePremium_cuandoEvaluaRecetaConAutorPreferido_entoncesLeGusta() {
        // Dado (clientePremium preconfigurado con autores "Gato Dumas" y "Francis Mallmann")
        // asadoVegetariano es de "Gato Dumas"

        // Cuando & Entonces
        assertTrue(clientePremium.leGusta(asadoVegetariano));
    }

    @Test
    public void dadoClientePremium_cuandoEvaluaRecetaConAutorNoPreferido_entoncesNoLeGusta() {
        // Dado (clientePremium preconfigurado con autores "Gato Dumas" y "Francis Mallmann")
        // ensalada es de "Chef Sol"

        // Cuando & Entonces
        assertFalse(clientePremium.leGusta(ensalada));
    }
}
