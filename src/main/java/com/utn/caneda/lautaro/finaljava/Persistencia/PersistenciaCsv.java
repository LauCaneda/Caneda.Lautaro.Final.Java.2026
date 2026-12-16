package com.utn.caneda.lautaro.finaljava.Persistencia;

import com.utn.caneda.lautaro.finaljava.Modelo.Auto;
import com.utn.caneda.lautaro.finaljava.Modelo.Camion;
import com.utn.caneda.lautaro.finaljava.Modelo.Moto;
import com.utn.caneda.lautaro.finaljava.Modelo.TipoCombustible;
import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaCsv {

    public static void guardar(List<? extends Vehiculo> vehiculos, String ruta) throws IOException {
        Archivos.crearCarpeta(ruta);
        try (BufferedWriter escritor = Files.newBufferedWriter(Path.of(ruta))) {
            for (Vehiculo v : vehiculos) {
                escritor.write(v.aCsv());
                escritor.newLine();
            }
        }
    }
    public static List<Vehiculo> cargar(String ruta) throws IOException {
        List<Vehiculo> vehiculos = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(Path.of(ruta))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.isBlank()) {
                    vehiculos.add(lineaAVehiculo(linea));
                }
            }
        }
        return vehiculos;
    }
    
    //convierte los datos de una linea a un objeto del tipo que corresponda
    private static Vehiculo lineaAVehiculo(String linea) {
        String[] vehiculo = linea.split(";");
        String patente = vehiculo[1];
        int nivel = Integer.parseInt(vehiculo[2]);
        int ruedas = Integer.parseInt(vehiculo[3]);
        TipoCombustible tipo = TipoCombustible.valueOf(vehiculo[4]);

        switch (vehiculo[0]) {
            case "AUTO":
                return new Auto(patente, nivel, ruedas, tipo,
                    Integer.parseInt(vehiculo[5]), Boolean.parseBoolean(vehiculo[6]));
            case "MOTO":
                return new Moto(patente, nivel, ruedas, tipo,
                    Integer.parseInt(vehiculo[5]), Boolean.parseBoolean(vehiculo[6]));
            case "CAMION":
                return new Camion(patente, nivel, ruedas, tipo,
                    Double.parseDouble(vehiculo[5]), Boolean.parseBoolean(vehiculo[6]));
            default:
                throw new IllegalArgumentException("Tipo de vehículo desconocido: " + vehiculo[0]);
        }
    }
}
