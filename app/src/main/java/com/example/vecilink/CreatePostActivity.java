package com.example.vecilink;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class CreatePostActivity extends AppCompatActivity {

    private Toolbar toolbar;

    private EditText etTitulo, etDescripcion, etUsuario, etUbicacion;
    private Button btnPublicar, btnSeleccionarImagen;
    private ImageView imgPreview;

    private Uri imageUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);

        toolbar = findViewById(R.id.toolbarCreatePost);
        setSupportActionBar(toolbar);

        etTitulo = findViewById(R.id.etTitulo);
        etDescripcion = findViewById(R.id.etDescripcion);
        etUsuario = findViewById(R.id.etUsuario);
        etUbicacion = findViewById(R.id.etUbicacion);

        btnPublicar = findViewById(R.id.btnPublicar);
        btnSeleccionarImagen = findViewById(R.id.btnSeleccionarImagen);
        imgPreview = findViewById(R.id.imgPreview);

        // 🔥 Seleccionar imagen
        ActivityResultLauncher<String> imagePicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {
                            if (uri != null) {
                                imageUri = uri;
                                imgPreview.setImageURI(uri);
                            }
                        }
                );

        btnSeleccionarImagen.setOnClickListener(v -> {
            imagePicker.launch("image/*");
        });

        // 🔥 Publicar
        btnPublicar.setOnClickListener(v -> {

            Intent result = new Intent();
            result.putExtra("titulo", etTitulo.getText().toString());
            result.putExtra("descripcion", etDescripcion.getText().toString());
            result.putExtra("usuario", etUsuario.getText().toString());
            result.putExtra("ubicacion", etUbicacion.getText().toString());
            result.putExtra("imagenUri", imageUri != null ? imageUri.toString() : "");

            setResult(RESULT_OK, result);
            finish();
        });
    }
}