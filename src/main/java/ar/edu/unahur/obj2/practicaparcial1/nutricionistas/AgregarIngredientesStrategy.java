package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public interface AgregarIngredientesStrategy {
    IReceta agregarIngredientes(IReceta recetaBase);
}
