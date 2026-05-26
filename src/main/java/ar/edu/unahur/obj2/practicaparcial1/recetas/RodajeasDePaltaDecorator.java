package ar.edu.unahur.obj2.practicaparcial1.recetas;

public class RodajeasDePaltaDecorator extends RecetaDecorator {

    public RodajeasDePaltaDecorator(IReceta receta) {
        super(receta);
    }

    @Override
    public Integer getValorNutricionalBase() {
        return super.getValorNutricionalBase() + 160;
    }
}
