package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;

public class PostActivity extends AppCompatActivity {


    private Toolbar toolbar;

    private ImageView imgPost;

    private TextView tvTituloPost;
    private TextView tvUsuarioPost;
    private TextView tvTelefonoPost;
    private TextView tvUbicacionPost;
    private TextView tvDescripcionPost;

    private Button btnContactarVecino;
    private Button btnVolverInicio;


    private String usuario;
    private String uidDestino;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post);



        toolbar = findViewById(R.id.toolbarPost);

        setSupportActionBar(toolbar);


        if (getSupportActionBar() != null) {

            getSupportActionBar()
                    .setDisplayHomeAsUpEnabled(true);

        }



        imgPost = findViewById(R.id.imgPost);


        tvTituloPost = findViewById(R.id.tvTituloPost);
        tvUsuarioPost = findViewById(R.id.tvUsuarioPost);
        tvTelefonoPost = findViewById(R.id.tvTelefonoPost);
        tvUbicacionPost = findViewById(R.id.tvUbicacionPost);
        tvDescripcionPost = findViewById(R.id.tvDescripcionPost);



        btnContactarVecino =
                findViewById(R.id.btnContactarVecino);


        btnVolverInicio =
                findViewById(R.id.btnVolverInicio);




        String titulo =
                getIntent().getStringExtra("titulo");


        String descripcion =
                getIntent().getStringExtra("descripcion");


        usuario =
                getIntent().getStringExtra("usuario");


        String telefono =
                getIntent().getStringExtra("telefono");


        String ubicacion =
                getIntent().getStringExtra("ubicacion");


        String imagenUri =
                getIntent().getStringExtra("imagenUri");



        // UID DEL CREADOR DE LA PUBLICACIÓN

        uidDestino =
                getIntent().getStringExtra("uidDestino");




        tvTituloPost.setText(titulo);


        tvDescripcionPost.setText(descripcion);


        tvUsuarioPost.setText(
                "Publicado por: " + usuario
        );


        tvTelefonoPost.setText(
                "📞 " + telefono
        );


        tvUbicacionPost.setText(
                "📍 " + ubicacion
        );





        if(imagenUri != null &&
                !imagenUri.isEmpty()){


            Glide.with(this)

                    .load(imagenUri)

                    .placeholder(
                            R.mipmap.ic_launcher
                    )

                    .error(
                            R.mipmap.ic_launcher
                    )

                    .into(imgPost);



        }else{


            imgPost.setImageResource(
                    R.mipmap.ic_launcher
            );


        }







        // CONTACTAR AL CREADOR

        btnContactarVecino.setOnClickListener(v -> {



            if(uidDestino == null ||
                    uidDestino.isEmpty()){

                return;

            }




            Intent intent =
                    new Intent(
                            PostActivity.this,
                            ChatActivity.class
                    );




            intent.putExtra(
                    "uidDestino",
                    uidDestino
            );



            intent.putExtra(
                    "nombreDestino",
                    usuario
            );



            intent.putExtra(
                    "telefono",
                    telefono
            );



            startActivity(intent);



        });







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






    @Override
    public boolean onSupportNavigateUp() {


        finish();

        return true;

    }


}