package com.utn.caneda.lautaro.finaljava.Gestion;

import java.util.Comparator;
import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;

// defino los criterios de ordenamiento y filtro

public class Criterios {
    public static final Comparator<Vehiculo> POR_COMBUSTIBLE =
        (a, b) -> Integer.compare(a.getNivelCombustible(), b.getNivelCombustible());
    
    public static final Comparator<Vehiculo> POR_ESTADO_RUEDAS = 
            (a, b) -> Integer.compare(a.getEstadoRuedas(), b.getEstadoRuedas());
    
    public static final Comparator<Vehiculo> POR_TIPO_COMBUSTIBLE =
            (a, b) -> a.getTipoCombustible().compareTo(b.getTipoCombustible());
}
