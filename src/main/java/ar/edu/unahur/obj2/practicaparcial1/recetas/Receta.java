package ar.edu.unahur.obj2.practicaparcial1.recetas;

public class Receta {

    protected String nombre;
    protected String autor;
    protected Integer valorNutricionalBase;
    protected Integer aniosDeTradicion;

    public Receta(
        String nombre,
        String autor,
        Integer valorNutricionalBase,
        Integer aniosDeTradicion
    ) {
        this.nombre = nombre;
        this.autor = autor;
        this.valorNutricionalBase = valorNutricionalBase;
        this.aniosDeTradicion = aniosDeTradicion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getValorNutricionalBase() {
        return valorNutricionalBase;
    }

    public Integer getAniosDeTradicion() {
        return aniosDeTradicion;
    }
}
