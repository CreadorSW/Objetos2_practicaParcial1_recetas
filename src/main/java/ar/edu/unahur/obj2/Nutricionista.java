package ar.edu.unahur.obj2;

import ar.edu.unahur.obj2.practicaparcial1.clientes.Cliente;
import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;
import java.util.ArrayList;
import java.util.List;

public class Nutricionista {

    private List<Receta> recetasDisponibles = new ArrayList<>();

    public List<Receta> getRecetasDisponibles() {
        return recetasDisponibles;
    }

    public void agregarReceta(Receta receta) {
        this.recetasDisponibles.add(receta);
    }

    public void visitarCliente(Cliente cliente) {
        Receta primeraRecetaAdecuada = recetasDisponibles
            .stream()
            .filter(cliente::leGusta)
            .findFirst()
            .orElse(null);
        if (primeraRecetaAdecuada != null) {
            // Ejemplo: según el criterio del nutricionista, le agrega semillas de chia
            Receta recetaDecorada = new RecetaConIngrediente(
                primeraRecetaAdecuada,
                "semillas de chia",
                490
            );

            // Si quisiera agregarle otro ingrediente más, simplemente la vuelve a decorar:
            recetaDecorada = new RecetaConIngrediente(
                recetaDecorada,
                "rodajas de palta",
                160
            );

            // El cliente recibe la receta decorada
            cliente.recibirReceta(recetaDecorada);
        }
    }
}
