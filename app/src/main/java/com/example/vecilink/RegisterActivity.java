package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etPassword;
    private EditText etPhone;
    private EditText etDistrict;

    private Button btnRegister;
    private Button btnBackLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Referencias
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etPhone = findViewById(R.id.etPhone);
        etDistrict = findViewById(R.id.etDistrict);

        btnRegister = findViewById(R.id.btnRegister);
        btnBackLogin = findViewById(R.id.btnBackLogin);

        // Botón Registrarse
        btnRegister.setOnClickListener(v -> {

            String nombre = etName.getText().toString().trim();
            String correo = etEmail.getText().toString().trim();
            String clave = etPassword.getText().toString().trim();
            String telefono = etPhone.getText().toString().trim();
            String distrito = etDistrict.getText().toString().trim();

            if (nombre.isEmpty() ||
                    correo.isEmpty() ||
                    clave.isEmpty() ||
                    telefono.isEmpty() ||
                    distrito.isEmpty()) {

                Toast.makeText(
                        RegisterActivity.this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Toast.makeText(
                    RegisterActivity.this,
                    "Registro exitoso",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    RegisterActivity.this,
                    HomeActivity.class
            );

            startActivity(intent);

            // Evita volver al registro
            finish();
        });

        // Volver al Login
        btnBackLogin.setOnClickListener(v -> {

            Intent intent = new Intent(
                    RegisterActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);

            finish();
        });
    }
}