package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.SearchView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vecilink.adapters.PublicacionAdapter;
import com.example.vecilink.models.Publicacion;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private SearchView searchView;
    private RecyclerView recyclerView;

    private Button btnPost;
    private Button btnChat;
    private Button btnNotifications;
    private Button btnProfile;

    private ArrayList<Publicacion> listaPublicaciones;
    private PublicacionAdapter adapter;

    // 🔥 Launcher para recibir datos del CreatePostActivity
    private ActivityResultLauncher<Intent> createPostLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Componentes
        searchView = findViewById(R.id.searchView);
        recyclerView = findViewById(R.id.recyclerViewHome);

        btnPost = findViewById(R.id.btnPost);
        btnChat = findViewById(R.id.btnChat);
        btnNotifications = findViewById(R.id.btnNotifications);
        btnProfile = findViewById(R.id.btnProfile);

        // RecyclerView
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        listaPublicaciones = new ArrayList<>();

        // Publicaciones de ejemplo
        // Publicaciones de ejemplo
        listaPublicaciones.add(
                new Publicacion(
                        "Taladro Bosch",
                        "Disponible para préstamo durante fines de semana",
                        "Juan Pérez",
                        "Las Moras",
                        ""
                )
        );

        listaPublicaciones.add(
                new Publicacion(
                        "Escalera de aluminio",
                        "Disponible por horas para trabajos domésticos",
                        "María López",
                        "Las Moras",
                        ""
                )
        );

        listaPublicaciones.add(
                new Publicacion(
                        "Servicio de electricista",
                        "Instalaciones eléctricas y mantenimiento residencial",
                        "Carlos Díaz",
                        "Las Moras",
                        ""
                )
        );

        listaPublicaciones.add(
                new Publicacion(
                        "Venta de plantas",
                        "Plantas ornamentales y medicinales",
                        "Ana Torres",
                        "Las Moras",
                        ""
                )
        );

        listaPublicaciones.add(
                new Publicacion(
                        "Se presta mezcladora de concreto",
                        "Disponible para pequeñas construcciones",
                        "Luis Rojas",
                        "Las Moras",
                        ""
                )
        );

        listaPublicaciones.add(
                new Publicacion(
                        "Clases particulares de matemáticas",
                        "Apoyo escolar para primaria y secundaria",
                        "Carmen Espinoza",
                        "Las Moras",
                        ""
                )
        );

        adapter = new PublicacionAdapter(
                this,
                listaPublicaciones
        );

        recyclerView.setAdapter(adapter);

        // 🔥 RECIBIR RESULTADO DE CREATE POST
        createPostLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {

                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {

                        Intent data = result.getData();

                        String titulo = data.getStringExtra("titulo");
                        String descripcion = data.getStringExtra("descripcion");
                        String usuario = data.getStringExtra("usuario");
                        String ubicacion = data.getStringExtra("ubicacion");

                        String imagenUri = data.getStringExtra("imagenUri");

                        listaPublicaciones.add(
                                new Publicacion(
                                        titulo,
                                        descripcion,
                                        usuario,
                                        ubicacion,
                                        imagenUri
                                )
                        );
                        adapter.notifyDataSetChanged();
                    }
                }
        );

        // 🔥 BOTÓN PUBLICAR (ABRE CREATEPOST)
        btnPost.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    CreatePostActivity.class
            );

            createPostLauncher.launch(intent);
        });

        // Navegación principal
        btnChat.setOnClickListener(v -> {
            startActivity(new Intent(this, ChatActivity.class));
        });

        btnNotifications.setOnClickListener(v -> {
            startActivity(new Intent(this, NotificationsActivity.class));
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
        });
    }

    // Menú Toolbar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(
                R.menu.menu_home,
                menu
        );

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        }

        if (id == R.id.menu_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }

        if (id == R.id.menu_logout) {

            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

            startActivity(intent);
            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}