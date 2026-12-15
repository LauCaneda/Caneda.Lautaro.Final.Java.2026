package com.utn.caneda.lautaro.finaljava.Modelo;

import com.google.gson.JsonObject;

public class Moto extends Vehiculo implements Acoplable{
    private int cilindrada;
    private boolean tieneSidecar;
    
    // constructores
    public Moto(String patente, int nivelCombustible, int estadoRuedas, TipoCombustible tipoCombustible, int cilindrada, boolean tieneSidecar) {
        super(patente, nivelCombustible, estadoRuedas, tipoCombustible);
        this.cilindrada = cilindrada;
        this.tieneSidecar = tieneSidecar;
    }
    
    public Moto(String patente, int nivelCombustible, int estadoRuedas, TipoCombustible tipoCombustible, int cilindrada) {
        this(patente, nivelCombustible, estadoRuedas, tipoCombustible, cilindrada, false);
    }
    
    public Moto(String patente, TipoCombustible tipoCombustible, int cilindrada) {
        this(patente, 100, 100, tipoCombustible, cilindrada, false);
    }
    
    
    // getters y setters
    public int getCilindrada() {return cilindrada;}
    public void setCilindrada(int cilindrada) {this.cilindrada = cilindrada;}

    public boolean isTieneSidecar() {return tieneSidecar;}
    public void setTieneSidecar(boolean tieneSidecar) {this.tieneSidecar = tieneSidecar;}
    
    
    // metodos
    @Override
    public void conducir(){
        if(getEstadoRuedas() > 0 && getNivelCombustible() > 0){
            gastarCombustible(5);
            gastarRuedas(3);
        }
    }
    
    @Override
    public void acoplar(){
        tieneSidecar = true;
    }
    
    @Override 
    public void desacoplar(){
        tieneSidecar = false;
    }
    
    @Override 
    public boolean estaAcoplado(){
        return tieneSidecar;
    }
    
    @Override
    public String toString() {
        return "Moto [" + super.toString() + ", cilindrada=" + cilindrada
            + ", sidecar=" + tieneSidecar + "]";
    }
    
    @Override
    public String aCsv() {
        return "MOTO;" + super.aCsv() + ";" + cilindrada + ";" + tieneSidecar;
    }
    
    @Override
    public JsonObject aJson() {
        JsonObject json = super.aJson();
        json.addProperty("tipo", "MOTO");
        json.addProperty("cilindrada", cilindrada);
        json.addProperty("tieneSidecar", tieneSidecar);
        return json;
    }
}

