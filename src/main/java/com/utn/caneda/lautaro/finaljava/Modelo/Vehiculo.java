package com.utn.caneda.lautaro.finaljava.Modelo;

import com.google.gson.JsonObject;
import com.utn.caneda.lautaro.finaljava.Excepciones.CombustibleIncorrectoException;
import java.io.Serializable;

public abstract class Vehiculo implements Comparable<Vehiculo>, Serializable{
    private String patente;
    private int nivelCombustible;
    private int estadoRuedas;
    private TipoCombustible tipoCombustible;


    //constructores
    public Vehiculo(String patente, int nivelCombustible, int estadoRuedas, TipoCombustible tipoCombustible) {
        this.patente = patente;
        this.nivelCombustible = nivelCombustible;
        this.estadoRuedas = estadoRuedas;
        this.tipoCombustible = tipoCombustible;
    }

    public Vehiculo(String patente, int nivelCombustible, TipoCombustible tipoCombustible){
        this(patente, nivelCombustible, 100, tipoCombustible);
    }

    public Vehiculo(String patente, TipoCombustible tipoCombustible){
        this(patente, 100, 100, tipoCombustible);
    }


    // getters y setters
    public String getPatente() {return patente;}
    public void setPatente(String patente) {this.patente = patente;}

    public int getNivelCombustible() {return nivelCombustible;}
    public void setNivelCombustible(int nivelCombustible) {this.nivelCombustible = nivelCombustible;}

    public int getEstadoRuedas() {return estadoRuedas;}
    public void setEstadoRuedas(int estadoRuedas) {this.estadoRuedas = estadoRuedas;}

    public TipoCombustible getTipoCombustible() {return tipoCombustible;}
    public void setTipoCombustible(TipoCombustible tipoCombustible) {this.tipoCombustible = tipoCombustible;}
    
    
    //metodos
    public abstract void conducir();
    
    protected void gastarRuedas(int cantidad) {
        estadoRuedas = estadoRuedas - cantidad;
        if (estadoRuedas < 0) {
            estadoRuedas = 0;
        }

    }
    
    protected void gastarCombustible(int cantidad) {
    nivelCombustible = nivelCombustible - cantidad;
    if (nivelCombustible < 0) {
        nivelCombustible = 0;
    }
}
    
    public void cargarCombustible(TipoCombustible tipo)throws CombustibleIncorrectoException {
        if (tipo != tipoCombustible) {
            throw new CombustibleIncorrectoException(
                "Este vehículo usa " + tipoCombustible + ", no " + tipo);
        }
        nivelCombustible = 100;
    }
    
    public void cambiarRuedas(){
        estadoRuedas = 100;
    }
    
    @Override
    public int compareTo(Vehiculo otro) {
        return(patente.compareToIgnoreCase(otro.patente));
    }

    @Override
    public String toString() {
        return "patente=" + patente + ", combustible=" + nivelCombustible
            + "%, ruedas=" + estadoRuedas + "%, tipo=" + tipoCombustible;
    }
    
    public String aCsv() {
        return patente + ";" + nivelCombustible + ";" + estadoRuedas + ";" + tipoCombustible;
    }
    
    public JsonObject aJson() {
        JsonObject json = new JsonObject();
        json.addProperty("patente", patente);
        json.addProperty("nivelCombustible", nivelCombustible);
        json.addProperty("estadoRuedas", estadoRuedas);
        json.addProperty("tipoCombustible", tipoCombustible.name());
        return json;
    }
}
