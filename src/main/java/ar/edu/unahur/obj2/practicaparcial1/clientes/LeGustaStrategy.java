package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;

public interface LeGustaStrategy {
    // En Java en una interfaz todos los métodos son abstractos y públicos por defecto.
    boolean leGusta(IReceta receta);
}
