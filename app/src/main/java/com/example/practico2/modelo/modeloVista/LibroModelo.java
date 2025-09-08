package com.example.practico2.modelo.modeloVista;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.practico2.R;
import com.example.practico2.modelo.modelo.Libro;

import java.util.ArrayList;
import java.util.List;

public class LibroModelo extends ViewModel {

    private final List<Libro> listaLibros = new ArrayList<>();
    private final MutableLiveData<Libro> libroSeleccionado = new MutableLiveData<>();

    public LibroModelo() {
        listaLibros.add(new Libro(
                "El Hobbit",
                "J.R.R. Tolkien",
                "1937",
                300,
                "El Hobbit es una novela de fantasía publicada en 1937. Narra el viaje de Bilbo Bolsón acompañado por un grupo de enanos en busca de un tesoro custodiado por el dragón Smaug.",
                R.drawable.hobbit
        ));

        listaLibros.add(new Libro(
                "El Quijote",
                "Miguel de Cervantes",
                "1605",
                863,
                "La historia de un hidalgo que, obsesionado con los libros de caballería, decide convertirse en caballero andante y vivir aventuras junto a su fiel escudero Sancho Panza.",
                R.drawable.quijote
        ));

        listaLibros.add(new Libro(
                "1984",
                "George Orwell",
                "1949",
                328,
                "Una distopía que describe un régimen totalitario donde el Gran Hermano vigila todos los aspectos de la vida, suprimiendo la libertad y controlando el pensamiento.",
                R.drawable.orwell1984
        ));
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