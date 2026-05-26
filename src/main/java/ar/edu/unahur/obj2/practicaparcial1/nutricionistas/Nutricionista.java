package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import ar.edu.unahur.obj2.practicaparcial1.clientes.Cliente;
import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;
import java.util.ArrayList;
import java.util.List;

public class Nutricionista {

    private String nombre;
    private List<IReceta> recetasDisponibles = new ArrayList<>();
    private AgregarIngredientesStrategy agregarIngredientesStrategy;

    public Nutricionista(
        String nombre,
        AgregarIngredientesStrategy agregarIngredientes
    ) {
        this.nombre = nombre;
        this.agregarIngredientesStrategy = agregarIngredientes;
    }

    public List<IReceta> getIRecetasDisponibles() {
        return recetasDisponibles;
    }

    public void agregarIReceta(IReceta IReceta) {
        this.recetasDisponibles.add(IReceta);
    }

    public void setAgregarIngredientes(
        AgregarIngredientesStrategy agregarIngredientes
    ) {
        this.agregarIngredientesStrategy = agregarIngredientes;
    }

    public void visitarCliente(Cliente cliente) {
        IReceta primeraIRecetaAdecuada = recetasDisponibles
            .stream()
            .filter(cliente::leGusta)
            .findFirst()
            .orElse(null);

        if (primeraIRecetaAdecuada != null) {
            IReceta recetaDecorada =
                agregarIngredientesStrategy.agregarIngredientes(
                    primeraIRecetaAdecuada
                );
            cliente.recibirReceta(recetaDecorada);
        } else {
            IReceta recetaEmergencia = new Receta("batido mágico", this.nombre, 2000, 0);
            cliente.recibirReceta(recetaEmergencia);
        }
    }
}
