package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ProfileActivity extends AppCompatActivity {

    private Toolbar toolbar;

    private Button btnEditProfile;
    private Button btnMyPosts;
    private Button btnSettings;
    private Button btnNotifications;
    private Button btnBackHome;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Toolbar
        toolbar = findViewById(R.id.toolbarProfile);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Referencias
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnMyPosts = findViewById(R.id.btnMyPosts);
        btnSettings = findViewById(R.id.btnSettings);
        btnNotifications = findViewById(R.id.btnNotifications);
        btnBackHome = findViewById(R.id.btnBackHome);
        btnLogout = findViewById(R.id.btnLogout);

        // Editar perfil (simulado)
        btnEditProfile.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Función en desarrollo",
                    Toast.LENGTH_SHORT
            ).show();

        });

        // Mis publicaciones
        btnMyPosts.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            PostActivity.class
                    );

            intent.putExtra(
                    "titulo",
                    "Mi publicación de ejemplo"
            );

            intent.putExtra(
                    "descripcion",
                    "Este es un ejemplo de publicación creada por el usuario."
            );

            intent.putExtra(
                    "usuario",
                    "Juan Pérez"
            );

            intent.putExtra(
                    "ubicacion",
                    "Barrio Central"
            );

            startActivity(intent);

        });

        // Configuración
        btnSettings.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            SettingsActivity.class
                    );

            startActivity(intent);

        });

        // Notificaciones
        btnNotifications.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            NotificationsActivity.class
                    );

            startActivity(intent);

        });

        // Volver al inicio
        btnBackHome.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            HomeActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            );

            startActivity(intent);

            finish();

        });

        // Cerrar sesión
        btnLogout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ProfileActivity.this,
                            LoginActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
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