package com.utn.caneda.lautaro.finaljava.Persistencia;

import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaDat {
    
    public static void guardar(List<? extends Vehiculo> vehiculos, String ruta) throws IOException {
        Archivos.crearCarpeta(ruta);
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(ruta))) {
            salida.writeObject(new ArrayList<>(vehiculos));
        }
    }

    public static List<Vehiculo> cargar(String ruta) throws IOException, ClassNotFoundException {
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(ruta))) {
            return (List<Vehiculo>) entrada.readObject();
        }
    }
}
