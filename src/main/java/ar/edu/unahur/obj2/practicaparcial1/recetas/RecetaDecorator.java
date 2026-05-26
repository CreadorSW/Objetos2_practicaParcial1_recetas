package ar.edu.unahur.obj2.practicaparcial1.recetas;

public class RecetaDecorator implements IReceta {

    //wrappe
    private IReceta receta;

    public RecetaDecorator(IReceta receta) {
        this.receta = receta;
    }

    @Override
    public String getNombre() {
        return receta.getNombre();
    }

    @Override
    public String getAutor() {
        return receta.getAutor();
    }

    @Override
    public Integer getValorNutricionalBase() {
        return receta.getValorNutricionalBase();
    }

    @Override
    public Integer getAniosDeTradicion() {
        return receta.getAniosDeTradicion();
    }
}
