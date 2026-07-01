package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SettingsActivity extends AppCompatActivity {

    private Toolbar toolbar;

    private Button btnEditAccount;
    private Button btnNotificationSettings;
    private Button btnHelp;
    private Button btnAbout;
    private Button btnBackProfile;
    private Button btnLogoutSettings;

    private Switch switchDarkMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Toolbar
        toolbar = findViewById(R.id.toolbarSettings);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Componentes
        btnEditAccount = findViewById(R.id.btnEditAccount);
        btnNotificationSettings = findViewById(R.id.btnNotificationSettings);
        btnHelp = findViewById(R.id.btnHelp);
        btnAbout = findViewById(R.id.btnAbout);
        btnBackProfile = findViewById(R.id.btnBackProfile);
        btnLogoutSettings = findViewById(R.id.btnLogoutSettings);

        switchDarkMode = findViewById(R.id.switchDarkMode);

        // Editar cuenta
        btnEditAccount.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Editar cuenta próximamente",
                    Toast.LENGTH_SHORT
            ).show();

        });

        // Notificaciones
        btnNotificationSettings.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            SettingsActivity.this,
                            NotificationsActivity.class
                    );

            startActivity(intent);

        });

        // Modo oscuro (simulado)
        switchDarkMode.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    if (isChecked) {

                        Toast.makeText(
                                this,
                                "Modo oscuro activado",
                                Toast.LENGTH_SHORT
                        ).show();

                    } else {

                        Toast.makeText(
                                this,
                                "Modo oscuro desactivado",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                });

        // Ayuda
        btnHelp.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Contacto: soporte@vecilink.com",
                    Toast.LENGTH_LONG
            ).show();

        });

        // Acerca de
        btnAbout.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "VeciLink v1.0\nAplicación comunitaria para vecinos.",
                    Toast.LENGTH_LONG
            ).show();

        });

        // Volver al perfil
        btnBackProfile.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            SettingsActivity.this,
                            ProfileActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            );

            startActivity(intent);

            finish();

        });

        // Cerrar sesión
        btnLogoutSettings.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            SettingsActivity.this,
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

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}