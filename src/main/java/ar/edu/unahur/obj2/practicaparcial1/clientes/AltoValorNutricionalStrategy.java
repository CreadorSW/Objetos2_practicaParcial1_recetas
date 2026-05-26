package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public class AltoValorNutricionalStrategy implements LeGustaStrategy {

    private Integer cantidadMinimaDeCalorias;

    public AltoValorNutricionalStrategy(Integer cantidadMinimaDeCalorias) {
        this.cantidadMinimaDeCalorias = cantidadMinimaDeCalorias;
    }

    @Override
    public boolean leGusta(IReceta receta) {
        return receta.getValorNutricionalBase() > cantidadMinimaDeCalorias;
    }
}
