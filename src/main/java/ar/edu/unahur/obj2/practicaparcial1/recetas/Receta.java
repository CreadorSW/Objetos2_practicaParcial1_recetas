package ar.edu.unahur.obj2.practicaparcial1.recetas;

public class Receta implements IReceta {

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

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getAutor() {
        return autor;
    }

    @Override
    public Integer getValorNutricionalBase() {
        return valorNutricionalBase;
    }

    @Override
    public Integer getAniosDeTradicion() {
        return aniosDeTradicion;
    }
}
