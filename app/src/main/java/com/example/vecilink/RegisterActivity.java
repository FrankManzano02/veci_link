package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class RegisterActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etEmail;
    private EditText etPassword;
    private EditText etPhone;
    private EditText etDistrict;

    private Button btnRegister;
    private Button btnBackLogin;

    // Firebase
    private FirebaseAuth mAuth;
    private DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Inicializar Firebase
        mAuth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance().getReference("usuarios");

        // Referencias
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etPhone = findViewById(R.id.etPhone);
        etDistrict = findViewById(R.id.etDistrict);

        btnRegister = findViewById(R.id.btnRegister);
        btnBackLogin = findViewById(R.id.btnBackLogin);

        // Botón Registrarse
        btnRegister.setOnClickListener(v -> registrarUsuario());

        // Volver al Login
        btnBackLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void registrarUsuario() {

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

            Toast.makeText(this,
                    "Complete todos los campos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (clave.length() < 6) {
            Toast.makeText(this,
                    "La contraseña debe tener al menos 6 caracteres",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        mAuth.createUserWithEmailAndPassword(correo, clave)
                .addOnCompleteListener(this, task -> {

                    if (task.isSuccessful()) {

                        String uid = mAuth.getCurrentUser().getUid();

                        Usuario usuario = new Usuario(
                                nombre,
                                correo,
                                telefono,
                                distrito
                        );

                        database.child(uid)
                                .setValue(usuario)
                                .addOnSuccessListener(unused -> {

                                    Toast.makeText(RegisterActivity.this,
                                            "Registro exitoso",
                                            Toast.LENGTH_SHORT).show();

                                    Intent intent = new Intent(
                                            RegisterActivity.this,
                                            HomeActivity.class);

                                    startActivity(intent);
                                    finish();

                                })
                                .addOnFailureListener(e -> {

                                    Toast.makeText(RegisterActivity.this,
                                            "Error al guardar datos",
                                            Toast.LENGTH_LONG).show();

                                });

                    } else {

                        Toast.makeText(RegisterActivity.this,
                                task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();

                    }

                });
    }
}