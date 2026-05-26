package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.IReceta;
import java.util.ArrayList;
import java.util.List;

// Al principio hicimos strategy y recibía Receta, pero cuando aplicamos decorator, todos los Receta del proyecto pasaron a ser IReceta...esa es la gracia de Decorator!!
public class Cliente {

    private Integer DNI;
    private LeGustaStrategy criterio;
    private List<IReceta> recetasRecibidas = new ArrayList<>();

    public Cliente(Integer DNI, LeGustaStrategy criterio) {
        this.DNI = DNI;
        this.criterio = criterio;
    }

    public boolean leGusta(IReceta receta) {
        return criterio.leGusta(receta);
    }

    public Integer getDNI() {
        return DNI;
    }

    public LeGustaStrategy getCriterio() {
        return criterio;
    }

    public void setCriterio(LeGustaStrategy criterio) {
        this.criterio = criterio;
    }

    public List<IReceta> getRecetasRecibidas() {
        return recetasRecibidas;
    }

    public Integer getValorNutricionalTotal() {
        return recetasRecibidas
            .stream()
            .mapToInt(IReceta::getValorNutricionalBase)
            .sum();
    }

    public void recibirReceta(IReceta receta) {
        recetasRecibidas.add(receta);
    }
}
