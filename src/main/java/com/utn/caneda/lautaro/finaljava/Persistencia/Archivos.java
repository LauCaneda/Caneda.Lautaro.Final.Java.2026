package com.utn.caneda.lautaro.finaljava.Persistencia;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Archivos {
     
    // si la carpeta no existe, la crea
    public static void crearCarpeta(String ruta) throws IOException {
        Path carpeta = Path.of(ruta).getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
    }
}
