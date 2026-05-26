package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class RecetaTradicionalStrategy implements LeGustaStrategy {

    @Override
    public boolean leGusta(IReceta receta) {
        return receta.getAniosDeTradicion() >= 20;
    }
}
