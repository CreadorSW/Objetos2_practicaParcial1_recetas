package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;

public class RecetaTradicionalStrategy implements LeGustaStrategy {

    @Override
    public boolean leGusta(Receta receta) {
        return receta.getAniosDeTradicion() >= 20;
    }
}
