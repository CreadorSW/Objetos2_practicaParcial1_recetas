package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import java.util.Set;

public class PremiumStrategy implements LeGustaStrategy {

    private final Set<String> autoresPreferidos;

    public PremiumStrategy(Set<String> autoresPreferidos) {
        this.autoresPreferidos = autoresPreferidos;
    }

    @Override
    public boolean leGusta(IReceta receta) {
        return autoresPreferidos.contains(receta.getAutor());
    }
}
