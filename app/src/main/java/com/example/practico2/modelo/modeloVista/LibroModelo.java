package com.example.practico2.modelo.modeloVista;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.practico2.modelo.modelo.Libro;

import java.util.ArrayList;
import java.util.List;

public class LibroModelo extends ViewModel {

    private final List<Libro> listaLibros = new ArrayList<>();
    private final MutableLiveData<Libro> libroSeleccionado = new MutableLiveData<>();

    public LibroModelo() {
        // Lista de libros de ejemplo
        listaLibros.add(new Libro("El Quijote", "Miguel de Cervantes", 1605));
        listaLibros.add(new Libro("Cien Años de Soledad", "Gabriel García Márquez", 1967));
        listaLibros.add(new Libro("1984", "George Orwell", 1949));
    }

    public void buscarLibro(String titulo) {
        for (Libro l : listaLibros) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                libroSeleccionado.setValue(l);
                return;
            }
        }
        libroSeleccionado.setValue(null); // no encontrado
    }

    public LiveData<Libro> getLibroSeleccionado() {
        return libroSeleccionado;
    }
}