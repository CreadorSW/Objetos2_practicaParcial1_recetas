package ar.edu.unahur.obj2.practicaparcial1.nutricionistas;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import ar.edu.unahur.obj2.practicaparcial1.recetas.RodajeasDePaltaDecorator;
import ar.edu.unahur.obj2.practicaparcial1.recetas.SemillasDeChiaDecorator;

public class AgregarChiaYPaltaStrategy implements AgregarIngredientesStrategy {

    @Override
    public IReceta agregarIngredientes(IReceta recetaBase) {
        return new RodajeasDePaltaDecorator(
            new SemillasDeChiaDecorator(recetaBase)
        );
    }
}
