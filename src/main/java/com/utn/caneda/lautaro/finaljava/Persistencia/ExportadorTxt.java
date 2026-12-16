package com.utn.caneda.lautaro.finaljava.Persistencia;

import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ExportadorTxt {
    
    //exporta la lista a archivo .txt
    public static void exportar(List<? extends Vehiculo> vehiculos, String filtro, String ruta)
            throws IOException {
        Archivos.crearCarpeta(ruta);

        List<String> lineas = new ArrayList<>();
        lineas.add("==============================");
        lineas.add("LISTADO DE VEHICULOS");
        lineas.add("Filtro aplicado: " + filtro);
        lineas.add("Total de registros: " + vehiculos.size());
        lineas.add("==============================");

        int numero = 1;
        for (Vehiculo v : vehiculos) {
            lineas.add(numero + ". " + v);
            numero++;
        }

        lineas.add("==============================");
        Files.write(Path.of(ruta), lineas);
    }
}
