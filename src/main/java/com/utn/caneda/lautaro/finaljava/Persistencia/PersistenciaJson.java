package com.utn.caneda.lautaro.finaljava.Persistencia;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.utn.caneda.lautaro.finaljava.Modelo.Auto;
import com.utn.caneda.lautaro.finaljava.Modelo.Camion;
import com.utn.caneda.lautaro.finaljava.Modelo.Moto;
import com.utn.caneda.lautaro.finaljava.Modelo.TipoCombustible;
import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaJson {

    public static void guardar(List<? extends Vehiculo> vehiculos, String ruta) throws IOException {
        Archivos.crearCarpeta(ruta);

        JsonArray lista = new JsonArray();
        for (Vehiculo v : vehiculos) {
            lista.add(v.aJson());
        }

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Files.writeString(Path.of(ruta), gson.toJson(lista));
    }
    
    public static List<Vehiculo> cargar(String ruta) throws IOException {
        String texto = Files.readString(Path.of(ruta));
        JsonArray lista = JsonParser.parseString(texto).getAsJsonArray();

        List<Vehiculo> vehiculos = new ArrayList<>();
        for (JsonElement elemento : lista) {
            vehiculos.add(jsonAVehiculo(elemento.getAsJsonObject()));
        }
        return vehiculos;
    }

    //convierte los datos de un objeto json a un objeto del tipo que corresponda
    private static Vehiculo jsonAVehiculo(JsonObject json) {
        String patente = json.get("patente").getAsString();
        int nivel = json.get("nivelCombustible").getAsInt();
        int ruedas = json.get("estadoRuedas").getAsInt();
        TipoCombustible tipo = TipoCombustible.valueOf(json.get("tipoCombustible").getAsString());

        switch (json.get("tipo").getAsString()) {
            case "AUTO":
                return new Auto(patente, nivel, ruedas, tipo,
                    json.get("cantidadPuertas").getAsInt(),
                    json.get("aireAcondicionado").getAsBoolean());
            case "MOTO":
                return new Moto(patente, nivel, ruedas, tipo, 
                json.get("cilindrada").getAsInt(),
                json.get("tieneSidecar").getAsBoolean());
            case "CAMION":
                return new Camion(patente, nivel, ruedas, tipo, 
                json.get("capacidadDeCarga").getAsDouble(),
                json.get("tieneAcoplado").getAsBoolean());
            default:
                throw new IllegalArgumentException(
                    "Tipo de vehículo desconocido: " + json.get("tipo").getAsString());
        }
    }
}