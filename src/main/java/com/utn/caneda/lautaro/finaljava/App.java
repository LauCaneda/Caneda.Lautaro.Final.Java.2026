package com.utn.caneda.lautaro.finaljava;

import com.utn.caneda.lautaro.finaljava.Gestion.Gestor;
import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;
import com.utn.caneda.lautaro.finaljava.interfaz.VentanaPrincipal;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private final Gestor<Vehiculo> gestor = new Gestor<>();
    
    @Override
    public void start(Stage stage) throws Exception {
        VentanaPrincipal ventana = new VentanaPrincipal(gestor);

        stage.setTitle("Gestión de vehículos");
        stage.setScene(new Scene(ventana.crearRaiz(), 1200, 680));
        stage.show();
    }
    
    public static void main(String[] args) {
        launch();
    }
}