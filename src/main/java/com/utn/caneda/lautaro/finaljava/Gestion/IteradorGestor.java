package com.utn.caneda.lautaro.finaljava.Gestion;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

// iterador propio que recorre la lista con hasNext() y next()

public class IteradorGestor<T> implements Iterator<T> {
    private final List<T> elementos;
    private int posicion = 0;

    public IteradorGestor(List<T> elementos) {
        this.elementos = elementos;
    }

    @Override
    public boolean hasNext() {
        return posicion < elementos.size();
    }

    @Override
    public T next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No hay más elementos");
        }
        return elementos.get(posicion++);
    }
}