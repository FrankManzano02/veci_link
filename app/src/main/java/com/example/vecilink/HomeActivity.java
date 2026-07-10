package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vecilink.adapters.PublicacionAdapter;
import com.example.vecilink.models.Publicacion;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;


public class HomeActivity extends AppCompatActivity {


    private Toolbar toolbar;

    private SearchView searchView;

    private RecyclerView recyclerView;


    private Button btnPost;
    private Button btnChat;
    private Button btnNotifications;
    private Button btnProfile;



    private ArrayList<Publicacion> listaPublicaciones;

    private ArrayList<Publicacion> todasLasPublicaciones;


    private PublicacionAdapter adapter;



    private DatabaseReference database;



    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_home);



        toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);



        searchView = findViewById(R.id.searchView);


        recyclerView = findViewById(R.id.recyclerViewHome);



        btnPost = findViewById(R.id.btnPost);

        btnChat = findViewById(R.id.btnChat);

        btnNotifications = findViewById(R.id.btnNotifications);

        btnProfile = findViewById(R.id.btnProfile);





        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );



        listaPublicaciones = new ArrayList<>();

        todasLasPublicaciones = new ArrayList<>();




        adapter =
                new PublicacionAdapter(
                        this,
                        listaPublicaciones
                );


        recyclerView.setAdapter(adapter);





        database =
                FirebaseDatabase.getInstance()
                        .getReference("publicaciones");





        cargarPublicaciones();




        // BUSCADOR

        searchView.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {


                    @Override
                    public boolean onQueryTextSubmit(String query) {

                        buscarPublicacion(query);

                        return true;
                    }



                    @Override
                    public boolean onQueryTextChange(String newText) {


                        buscarPublicacion(newText);


                        return true;
                    }


                }
        );







        btnPost.setOnClickListener(v -> {


            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            CreatePostActivity.class
                    );


            startActivity(intent);


        });






        btnChat.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            this,
                            ChatsActivity.class
                    )
            );

        });






        btnNotifications.setOnClickListener(v -> {


            startActivity(
                    new Intent(
                            this,
                            NotificationsActivity.class
                    )
            );


        });







        btnProfile.setOnClickListener(v -> {


            startActivity(
                    new Intent(
                            this,
                            ProfileActivity.class
                    )
            );


        });



    }









    private void cargarPublicaciones(){



        database.orderByChild("fecha")


                .addValueEventListener(
                        new ValueEventListener() {



                            @Override
                            public void onDataChange(
                                    @NonNull DataSnapshot snapshot) {



                                listaPublicaciones.clear();

                                todasLasPublicaciones.clear();




                                for(DataSnapshot data :
                                        snapshot.getChildren()) {



                                    Publicacion publicacion =
                                            data.getValue(
                                                    Publicacion.class
                                            );



                                    if(publicacion != null){


                                        todasLasPublicaciones.add(
                                                publicacion
                                        );


                                    }


                                }





                                // Más recientes primero

                                Collections.reverse(
                                        todasLasPublicaciones
                                );




                                listaPublicaciones.addAll(
                                        todasLasPublicaciones
                                );




                                adapter.notifyDataSetChanged();



                            }







                            @Override
                            public void onCancelled(
                                    @NonNull DatabaseError error) {



                                Toast.makeText(
                                        HomeActivity.this,
                                        "Error al cargar publicaciones",
                                        Toast.LENGTH_SHORT
                                ).show();


                            }



                        });



    }









    private void buscarPublicacion(String texto){



        listaPublicaciones.clear();




        if(texto.trim().isEmpty()){



            listaPublicaciones.addAll(
                    todasLasPublicaciones
            );



        }else{



            String busqueda =
                    texto.toLowerCase().trim();





            for(Publicacion p :
                    todasLasPublicaciones){





                String titulo =
                        p.getTitulo() != null ?
                                p.getTitulo().toLowerCase()
                                :
                                "";



                String descripcion =
                        p.getDescripcion() != null ?
                                p.getDescripcion().toLowerCase()
                                :
                                "";



                String usuario =
                        p.getUsuario() != null ?
                                p.getUsuario().toLowerCase()
                                :
                                "";



                String ubicacion =
                        p.getUbicacion() != null ?
                                p.getUbicacion().toLowerCase()
                                :
                                "";







                if(
                        titulo.contains(busqueda)

                                ||

                                descripcion.contains(busqueda)

                                ||

                                usuario.contains(busqueda)

                                ||

                                ubicacion.contains(busqueda)

                ){



                    listaPublicaciones.add(p);



                }




            }



        }




        adapter.notifyDataSetChanged();



    }









    @Override
    public boolean onCreateOptionsMenu(Menu menu){


        getMenuInflater()
                .inflate(
                        R.menu.menu_home,
                        menu
                );


        return true;


    }









    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {



        int id = item.getItemId();





        if(id == R.id.menu_logout){



            FirebaseAuth.getInstance()
                    .signOut();




            Intent intent =
                    new Intent(
                            this,
                            LoginActivity.class
                    );




            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );



            startActivity(intent);



            finish();



            return true;



        }





        return super.onOptionsItemSelected(item);



    }



}