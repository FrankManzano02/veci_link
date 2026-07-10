package com.example.vecilink;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.vecilink.models.Publicacion;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;


public class CreatePostActivity extends AppCompatActivity {


    private Toolbar toolbar;

    private EditText etTitulo;
    private EditText etDescripcion;

    private Button btnPublicar;
    private Button btnSeleccionarImagen;

    private ImageView imgPreview;


    private Uri imageUri;


    private DatabaseReference database;
    private DatabaseReference usuarios;

    private StorageReference storage;



    private String nombreUsuario = "";
    private String telefonoUsuario = "";
    private String direccionUsuario = "";




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_post);



        toolbar = findViewById(R.id.toolbarCreatePost);
        setSupportActionBar(toolbar);



        etTitulo = findViewById(R.id.etTitulo);
        etDescripcion = findViewById(R.id.etDescripcion);


        btnPublicar = findViewById(R.id.btnPublicar);
        btnSeleccionarImagen = findViewById(R.id.btnSeleccionarImagen);


        imgPreview = findViewById(R.id.imgPreview);




        database =
                FirebaseDatabase.getInstance()
                        .getReference("publicaciones");



        usuarios =
                FirebaseDatabase.getInstance()
                        .getReference("usuarios");



        storage =
                FirebaseStorage.getInstance()
                        .getReference();



        cargarDatosUsuario();




        ActivityResultLauncher<String> imagePicker =
                registerForActivityResult(
                        new ActivityResultContracts.GetContent(),
                        uri -> {

                            if(uri != null){

                                imageUri = uri;

                                imgPreview.setImageURI(uri);

                            }

                        }
                );




        btnSeleccionarImagen.setOnClickListener(v -> {

            imagePicker.launch("image/*");

        });





        btnPublicar.setOnClickListener(v -> {


            String titulo =
                    etTitulo.getText()
                            .toString()
                            .trim();



            String descripcion =
                    etDescripcion.getText()
                            .toString()
                            .trim();




            if(titulo.isEmpty()
                    || descripcion.isEmpty()){


                Toast.makeText(
                        this,
                        "Complete los campos obligatorios",
                        Toast.LENGTH_SHORT
                ).show();


                return;

            }



            String id =
                    database.push().getKey();



            if(id == null)
                return;




            if(imageUri != null){



                StorageReference imagenReferencia =
                        storage.child(
                                "publicaciones/"
                                        + id
                                        + ".jpg"
                        );



                imagenReferencia
                        .putFile(imageUri)

                        .addOnSuccessListener(taskSnapshot -> {


                            imagenReferencia
                                    .getDownloadUrl()

                                    .addOnSuccessListener(uri -> {


                                        guardarPublicacion(
                                                id,
                                                titulo,
                                                descripcion,
                                                uri.toString()
                                        );


                                    });


                        });



            }else{


                guardarPublicacion(
                        id,
                        titulo,
                        descripcion,
                        ""
                );


            }



        });


    }







    private void cargarDatosUsuario(){


        if(FirebaseAuth.getInstance()
                .getCurrentUser()==null){

            return;
        }



        String uid =
                FirebaseAuth.getInstance()
                        .getCurrentUser()
                        .getUid();




        usuarios.child(uid)

                .addListenerForSingleValueEvent(
                        new ValueEventListener() {


                            @Override
                            public void onDataChange(
                                    DataSnapshot snapshot) {



                                if(snapshot.exists()){


                                    nombreUsuario =
                                            snapshot.child("nombre")
                                                    .getValue(String.class);



                                    telefonoUsuario =
                                            snapshot.child("telefono")
                                                    .getValue(String.class);



                                    direccionUsuario =
                                            snapshot.child("distrito")
                                                    .getValue(String.class);



                                }



                            }



                            @Override
                            public void onCancelled(
                                    DatabaseError error) {


                            }


                        });



    }








    private void guardarPublicacion(
            String id,
            String titulo,
            String descripcion,
            String imagenUri){


        String uidUsuario =
                FirebaseAuth.getInstance()
                        .getCurrentUser()
                        .getUid();



        Publicacion publicacion =
                new Publicacion(

                        titulo,
                        descripcion,
                        nombreUsuario,
                        telefonoUsuario,
                        direccionUsuario,
                        imagenUri,
                        uidUsuario,
                        System.currentTimeMillis()

                );



        database.child(id)

                .setValue(publicacion)

                .addOnSuccessListener(unused -> {


                    Toast.makeText(
                            this,
                            "Publicación creada correctamente",
                            Toast.LENGTH_SHORT
                    ).show();


                    finish();


                })

                .addOnFailureListener(e -> {


                    Toast.makeText(
                            this,
                            "Error: " + e.getMessage(),
                            Toast.LENGTH_SHORT
                    ).show();


                });


    }

}