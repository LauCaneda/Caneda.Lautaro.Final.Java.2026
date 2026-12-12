package com.utn.caneda.lautaro.finaljava.Modelo;

import com.google.gson.JsonObject;

public class Camion extends Vehiculo implements Acoplable{
    private double capacidadDeCarga;
    private boolean tieneAcoplado;
    
    // constructores
    public Camion(String patente, int nivelCombustible, int estadoRuedas, TipoCombustible tipoCombustible, double capacidadDeCarga, boolean tieneAcoplado) {
        super(patente, nivelCombustible, estadoRuedas, tipoCombustible);
        this.capacidadDeCarga = capacidadDeCarga;
        this.tieneAcoplado = tieneAcoplado;
    }
    
    public Camion(String patente, int nivelCombustible, int estadoRuedas, TipoCombustible tipoCombustible, double capacidadDeCarga) {
        this(patente, nivelCombustible, estadoRuedas, tipoCombustible, capacidadDeCarga, false);
    }
    
    public Camion(String patente, TipoCombustible tipoCombustible, double capacidadDeCarga) {
        this(patente, 100, 100, tipoCombustible, capacidadDeCarga, false);
    }
    
    
    // getters y setters
    public double getCapacidadDeCarga() {return capacidadDeCarga;}
    public void setCapacidadDeCarga(double capacidadDeCarga) {this.capacidadDeCarga = capacidadDeCarga;}
    
    
    // metodos
    @Override
    public void conducir(){
        if(getEstadoRuedas() > 0 && getNivelCombustible() > 0){
            gastarCombustible(20);
            gastarRuedas(10);
        }
    }
    
    @Override
    public void acoplar(){
        tieneAcoplado = true;
    }
    
    @Override 
    public void desacoplar(){
        tieneAcoplado = false;
    }
    
    @Override 
    public boolean estaAcoplado(){
        return tieneAcoplado;
    }
    
    @Override
    public String toString() {
        return "Camion [" + super.toString() + ", carga=" + capacidadDeCarga
            + ", acoplado=" + tieneAcoplado + "]";
    }
    
    @Override
    public String aCsv() {
        return "CAMION;" + super.aCsv() + ";" + capacidadDeCarga + ";" + tieneAcoplado;
    }
    
    @Override
    public JsonObject aJson() {
        JsonObject json = super.aJson();
        json.addProperty("tipo", "CAMION");
        json.addProperty("capacidadDeCarga", capacidadDeCarga);
        json.addProperty("tieneAcoplado", tieneAcoplado);
        return json;
    }
}
