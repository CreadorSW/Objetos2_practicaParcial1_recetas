package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class ComeTuttiStrategy implements LeGustaStrategy {

    @Override
    public boolean leGusta(IReceta receta) {
        return true;
    }
}
