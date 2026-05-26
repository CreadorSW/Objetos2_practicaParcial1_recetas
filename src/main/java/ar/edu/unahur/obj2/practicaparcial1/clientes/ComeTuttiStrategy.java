package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;

public class ComeTuttiStrategy implements LeGustaStrategy {

    @Override
    public boolean leGusta(Receta receta) {
        return true;
    }
}
