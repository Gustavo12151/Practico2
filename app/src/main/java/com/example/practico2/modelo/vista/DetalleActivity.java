package com.example.practico2.modelo.vista;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;

import com.example.practico2.databinding.ActivityDetalleBinding;

public class DetalleActivity extends AppCompatActivity {

    private ActivityDetalleBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetalleBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Recibir datos del intent
        String titulo = getIntent().getStringExtra("titulo");
        String autor = getIntent().getStringExtra("autor");
        int anio = getIntent().getIntExtra("anio", 0);

        // Mostrar en la UI
        binding.tvTitulo.setText("Título: " + titulo);
        binding.tvAutor.setText("Autor: " + autor);
        binding.tvAnio.setText("Año: " + anio);
    }
}