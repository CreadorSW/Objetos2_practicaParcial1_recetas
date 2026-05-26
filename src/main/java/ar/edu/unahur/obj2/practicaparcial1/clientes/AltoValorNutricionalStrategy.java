package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;

public class AltoValorNutricionalStrategy implements LeGustaStrategy {

    private Integer cantidadMinimaDeCalorias;

    public AltoValorNutricionalStrategy(Integer cantidadMinimaDeCalorias) {
        this.cantidadMinimaDeCalorias = cantidadMinimaDeCalorias;
    }

    @Override
    public boolean leGusta(Receta receta) {
        return receta.getValorNutricionalBase() > cantidadMinimaDeCalorias;
    }
}
