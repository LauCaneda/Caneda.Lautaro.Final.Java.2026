package com.utn.caneda.lautaro.finaljava.Gestion;

import com.utn.caneda.lautaro.finaljava.Excepciones.PatenteDuplicadaException;
import com.utn.caneda.lautaro.finaljava.Excepciones.VehiculoNoEncontradoException;
import com.utn.caneda.lautaro.finaljava.Modelo.TipoCombustible;
import com.utn.caneda.lautaro.finaljava.Modelo.Vehiculo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Gestor<T extends Vehiculo> implements Crud<T, String> , Iterable<T>{
    private List<T> lista = new ArrayList<>();

    private int buscarIndice(String patente) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getPatente().equalsIgnoreCase(patente)) {
                return i;
            }
        }
        return -1;
    }
    
    private int validarIndice(String id) throws VehiculoNoEncontradoException {
        int indice = buscarIndice(id);
        if (indice == -1) {
            throw new VehiculoNoEncontradoException(
                "No se encontró el vehículo con patente " + id);
        }
        return indice;
    }

    @Override
    public void agregar(T elemento) throws PatenteDuplicadaException {
        if (buscarIndice(elemento.getPatente()) != -1) {
            throw new PatenteDuplicadaException(
                "Ya existe un vehículo con la patente " + elemento.getPatente());
        }
        lista.add(elemento);
    }
    
    public void agregarTodos(Collection<? extends T> elementos) throws PatenteDuplicadaException {
        for (T v : elementos) {
            agregar(v);
        }
    }
   
    public void limpiar() {
        lista.clear();
    }
    
    @Override
    public T buscar(String id) throws VehiculoNoEncontradoException {
        int indice = validarIndice(id);
        return lista.get(indice);
    }

    @Override
    public void eliminar(String id) throws VehiculoNoEncontradoException{
        int indice = validarIndice(id);
        lista.remove(indice);
    }
    
    @Override
    public void actualizar(String id, T nuevo) throws VehiculoNoEncontradoException, PatenteDuplicadaException {
        int indice = validarIndice(id);
        int indicePatente = buscarIndice(nuevo.getPatente());
        if (indicePatente != -1 && indicePatente != indice) {
            throw new PatenteDuplicadaException("Ya existe un vehículo con la patente " + nuevo.getPatente());
        }
        lista.set(indice, nuevo);
    }
    
    @Override
    public List<T> listar() {
        return new ArrayList<>(lista);
    }
    
    @Override
    public Iterator<T> iterator(){
        return new IteradorGestor<>(lista);
    }
    
    public void ordenar() {
        Collections.sort(lista);
    }

    public void ordenar(Comparator<? super T> criterio) {
        lista.sort(criterio);
    }
    
    public List<T> filtrar(Predicate<? super T> criterio) {
        List<T> resultado = new ArrayList<>();
        for (T v : lista) {
            if (criterio.test(v)) {
                resultado.add(v);
            }
        }
        return resultado;
    }
    
    public List<T> filtrarPorTipo(TipoCombustible tipo){
        return filtrar(v -> v.getTipoCombustible() == tipo);
    }
    
    public void aplicar(Consumer<? super T> accion) {
        for (T v : lista) {
            accion.accept(v);
        }
    }
    
    public <R> List<R> transformar(Function<? super T, ? extends R> funcion) {
        List<R> resultado = new ArrayList<>();
        for (T v : lista) {
            resultado.add(funcion.apply(v));
        }
        return resultado;
    }
    
}
