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



        String titulo = getIntent().getStringExtra("titulo");
        String autor = getIntent().getStringExtra("autor");
        String fecha = getIntent().getStringExtra("fecha");
        int paginas = getIntent().getIntExtra("paginas", 0);
        String resumen = getIntent().getStringExtra("resumen");


        int imagenResId = getIntent().getIntExtra("imagen", 0);
        if (imagenResId != 0) {
            binding.ivPortada.setImageResource(imagenResId);
        }


        binding.tvTitulo.setText("Título: " + titulo);
        binding.tvAutor.setText("Autor: " + autor);
        binding.tvFecha.setText("Fecha de publicación: " + fecha);
        binding.tvPaginas.setText("Páginas: " + paginas);
        binding.tvResumen.setText("Resumen: " + resumen);
    }
}