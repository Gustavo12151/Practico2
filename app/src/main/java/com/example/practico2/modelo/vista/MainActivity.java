package com.example.practico2.modelo.vista;

iimport androidx.appcompat.app.AppCompatActivity;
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

        // Conectar con el ViewModel (LibroModelo)
        libroModelo = new ViewModelProvider(this).get(LibroModelo.class);

        // Botón Buscar
        binding.btnBuscar.setOnClickListener(v -> {
            String titulo = binding.etTitulo.getText().toString();
            libroModelo.buscarLibro(titulo);
        });

        // Observar cambios en el libro seleccionado
        libroModelo.getLibroSeleccionado().observe(this, libro -> {
            if (libro != null) {
                Intent intent = new Intent(MainActivity.this, DetalleActivity.class);
                intent.putExtra("titulo", libro.getTitulo());
                intent.putExtra("autor", libro.getAutor());
                intent.putExtra("anio", libro.getAnio());
                startActivity(intent);
            } else {
                binding.tvResultado.setText("Libro no encontrado");
            }
        });
    }
}