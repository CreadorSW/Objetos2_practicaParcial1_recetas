package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.recetas.FrutosSecosDecorator;

public class AgregarFrutosSecosStrategy implements AgregarIngredientesStrategy {

    @Override
    public IReceta agregarIngredientes(IReceta recetaBase) {
        return new FrutosSecosDecorator(recetaBase);
    }
}
