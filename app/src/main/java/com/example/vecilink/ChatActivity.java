package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class ChatActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private TextView tvNombreVecino;
    private EditText etMensaje;
    private Button btnEnviar;
    private Button btnVolverHome;

    private ListView listViewMensajes;
    private ArrayList<String> mensajes;
    private ArrayAdapter<String> adapter;

    private String usuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Toolbar
        toolbar = findViewById(R.id.toolbarChat);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Componentes
        tvNombreVecino = findViewById(R.id.tvNombreVecino);
        etMensaje = findViewById(R.id.etMensaje);
        btnEnviar = findViewById(R.id.btnEnviar);
        btnVolverHome = findViewById(R.id.btnVolverHome);

        // IMPORTANTE:
        // En activity_chat.xml cambia RecyclerView por ListView
        listViewMensajes = findViewById(R.id.listViewMensajes);

        // Datos recibidos
        usuario = getIntent().getStringExtra("usuario");

        if (usuario == null) {
            usuario = "Vecino";
        }

        tvNombreVecino.setText(
                "Conversando con " + usuario
        );

        // Mensajes de ejemplo
        mensajes = new ArrayList<>();

        mensajes.add(usuario + ": Hola, ¿sigue disponible?");
        mensajes.add("Tú: Sí, todavía está disponible.");
        mensajes.add(usuario + ": Perfecto, pasaré mañana.");

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                mensajes
        );

        listViewMensajes.setAdapter(adapter);

        // Enviar mensaje
        btnEnviar.setOnClickListener(v -> {

            String mensaje =
                    etMensaje.getText()
                            .toString()
                            .trim();

            if (mensaje.isEmpty()) {

                Toast.makeText(
                        this,
                        "Escribe un mensaje",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            mensajes.add("Tú: " + mensaje);

            adapter.notifyDataSetChanged();

            etMensaje.setText("");

            listViewMensajes.smoothScrollToPosition(
                    mensajes.size() - 1
            );

        });

        // Volver al inicio
        btnVolverHome.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ChatActivity.this,
                            HomeActivity.class
                    );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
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