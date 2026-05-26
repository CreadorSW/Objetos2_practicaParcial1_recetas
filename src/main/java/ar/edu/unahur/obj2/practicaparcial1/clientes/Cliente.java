package ar.edu.unahur.obj2.practicaparcial1.clientes;

import ar.edu.unahur.obj2.practicaparcial1.recetas.Receta;
import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private Integer DNI;
    private LeGustaStrategy criterio;
    private List<Receta> recetasRecibidas = new ArrayList<>();

    public Cliente(Integer DNI, LeGustaStrategy criterio) {
        this.DNI = DNI;
        this.criterio = criterio;
    }

    public boolean leGusta(Receta receta) {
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

    public List<Receta> getRecetasRecibidas() {
        return recetasRecibidas;
    }

    public Integer getValorNutricionalTotal() {
        return recetasRecibidas
            .stream()
            .mapToInt(Receta::getValorNutricionalBase)
            .sum();
    }

    public void recibirReceta(Receta receta) {
        recetasRecibidas.add(receta);
    }
}
