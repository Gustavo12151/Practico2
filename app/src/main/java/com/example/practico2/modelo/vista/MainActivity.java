package com.example.practico2.modelo.vista;


import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;

import com.example.practico2.databinding.ActivityMainBinding;
import com.example.practico2.modelo.modelo.Libro;
import com.example.practico2.modelo.modeloVista.LibroModelo;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private LibroModelo libroModelo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        libroModelo = new ViewModelProvider(this).get(LibroModelo.class);

        binding.btnBuscar.setOnClickListener(v -> {
            String titulo = binding.etTitulo.getText().toString();
            libroModelo.buscarLibro(titulo);
        });

        libroModelo.getLibroSeleccionado().observe(this, libro -> {
            if (libro != null) {
                Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
                intent.putExtra("titulo", libro.getTitulo());
                intent.putExtra("autor", libro.getAutor());
                intent.putExtra("fecha", libro.getFechaPublicacion());
                intent.putExtra("paginas", libro.getCantidadHojas());
                intent.putExtra("resumen", libro.getResumen());
                intent.putExtra("imagen", libro.getImagenResId());
                startActivity(intent);
            } else {
                binding.tvResultado.setText("Libro no encontrado");
            }
        });
    }
}