package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class PostActivity extends AppCompatActivity {

    private Toolbar toolbar;

    private TextView tvTituloPost;
    private TextView tvUsuarioPost;
    private TextView tvUbicacionPost;
    private TextView tvDescripcionPost;

    private Button btnContactarVecino;
    private Button btnVolverInicio;

    private String usuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post);

        // Toolbar
        toolbar = findViewById(R.id.toolbarPost);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Componentes
        tvTituloPost = findViewById(R.id.tvTituloPost);
        tvUsuarioPost = findViewById(R.id.tvUsuarioPost);
        tvUbicacionPost = findViewById(R.id.tvUbicacionPost);
        tvDescripcionPost = findViewById(R.id.tvDescripcionPost);

        btnContactarVecino =
                findViewById(R.id.btnContactarVecino);

        btnVolverInicio =
                findViewById(R.id.btnVolverInicio);

        // Obtener datos enviados desde el RecyclerView
        String titulo =
                getIntent().getStringExtra("titulo");

        String descripcion =
                getIntent().getStringExtra("descripcion");

        usuario =
                getIntent().getStringExtra("usuario");

        String ubicacion =
                getIntent().getStringExtra("ubicacion");

        // Mostrar información
        tvTituloPost.setText(titulo);

        tvDescripcionPost.setText(descripcion);

        tvUsuarioPost.setText(
                "Publicado por: " + usuario
        );

        tvUbicacionPost.setText(
                "📍 " + ubicacion
        );

        // Ir al chat con el vecino
        btnContactarVecino.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            PostActivity.this,
                            ChatActivity.class
                    );

            intent.putExtra(
                    "usuario",
                    usuario
            );

            startActivity(intent);

        });

        // Volver al inicio
        btnVolverInicio.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            PostActivity.this,
                            HomeActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            );

            startActivity(intent);

            finish();

        });
    }

    // Botón atrás de la Toolbar
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}