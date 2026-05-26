package ar.edu.unahur.obj2.practicaparcial1.recetas;

public class FrutosSecosDecorator extends RecetaDecorator {

    public FrutosSecosDecorator(IReceta receta) {
        super(receta);
    }

    @Override
    public Integer getValorNutricionalBase() {
        return super.getValorNutricionalBase() + 594;
    }
}
