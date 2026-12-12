package com.utn.caneda.lautaro.finaljava.Modelo;

import com.google.gson.JsonObject;

public class Auto extends Vehiculo{
    private int cantidadPuertas;
    private boolean aireAcondicionado;

    // constructores
    public Auto(String patente, int nivelCombustible, int estadoRuedas, TipoCombustible tipoCombustible, int cantidadPuertas, boolean aireAcondicionado) {
        super(patente, nivelCombustible, estadoRuedas, tipoCombustible);
        this.cantidadPuertas = cantidadPuertas;
        this.aireAcondicionado = aireAcondicionado;
    }
    
    public Auto(String patente, int nivelCombustible, int estadoRuedas, TipoCombustible tipoCombustible, int cantidadPuertas) {
        this(patente, nivelCombustible, estadoRuedas, tipoCombustible, cantidadPuertas, true);
    }
    
    public Auto(String patente, TipoCombustible tipoCombustible) {
        this(patente, 100, 100, tipoCombustible, 4, true);
    }
    
    
    // getters y setters
    public int getCantidadPuertas() {return cantidadPuertas;}
    public void setCantidadPuertas(int cantidadPuertas) {this.cantidadPuertas = cantidadPuertas;}

    public boolean isAireAcondicionado() {return aireAcondicionado;}
    public void setAireAcondicionado(boolean aireAcondicionado) {this.aireAcondicionado = aireAcondicionado;}
    
    
    // metodos
    @Override
    public void conducir(){
        if(getEstadoRuedas() > 0 && getNivelCombustible() > 0){
            gastarCombustible(10);
            gastarRuedas(5);
        }
    }
    
    @Override
    public String toString() {
        return "Auto [" + super.toString() + ", puertas=" + cantidadPuertas
            + ", aire=" + aireAcondicionado + "]";
    }
    
    @Override
    public String aCsv() {
        return "AUTO;" + super.aCsv() + ";" + cantidadPuertas + ";" + aireAcondicionado;
    }
    
    @Override
    public JsonObject aJson() {
        JsonObject json = super.aJson();
        json.addProperty("tipo", "AUTO");
        json.addProperty("cantidadPuertas", cantidadPuertas);
        json.addProperty("aireAcondicionado", aireAcondicionado);
        return json;
    }
}
