package ar.edu.unahur.obj2.practicaparcial1.recetas;

public class SemillasDeChiaDecorator extends RecetaDecorator {

    // El constructor le pasa la receta al padre, quien a su vez lo tiene como wrappee. Entonces luego le pasa los mensajes al warappee
    public SemillasDeChiaDecorator(IReceta receta) {
        super(receta);
    }

    @Override
    public Integer getValorNutricionalBase() {
        return super.getValorNutricionalBase() + 490;
    }
}
