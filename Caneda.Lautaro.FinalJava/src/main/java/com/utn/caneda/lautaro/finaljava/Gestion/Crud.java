package com.utn.caneda.lautaro.finaljava.Gestion;

import com.utn.caneda.lautaro.finaljava.Excepciones.PatenteDuplicadaException;
import com.utn.caneda.lautaro.finaljava.Excepciones.VehiculoNoEncontradoException;
import java.util.List;

// t: tipo del objeto que se va a guardar
// k: elemento que va a funcionar como id
public interface Crud<T, K> {
    
    void agregar(T elemento) throws PatenteDuplicadaException;
    
    T buscar(K id) throws VehiculoNoEncontradoException;
    
    void actualizar(K id, T nuevo) throws VehiculoNoEncontradoException, PatenteDuplicadaException;
    
    void eliminar(K id) throws VehiculoNoEncontradoException;
    
    List<T> listar();
}
