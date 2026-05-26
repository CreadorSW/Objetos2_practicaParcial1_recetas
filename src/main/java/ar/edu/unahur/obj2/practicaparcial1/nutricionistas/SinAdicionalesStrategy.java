package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class SinAdicionalesStrategy implements AgregarIngredientesStrategy {

    @Override
    public IReceta agregarIngredientes(IReceta recetaBase) {
        return recetaBase;
    }
}
