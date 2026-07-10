package com.example.vecilink;


import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;


import com.example.vecilink.models.Mensaje;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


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



    private String uidDestino;

    private String nombreDestino;



    private DatabaseReference mensajesRef;




    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_chat);



        toolbar =
                findViewById(R.id.toolbarChat);


        setSupportActionBar(toolbar);



        tvNombreVecino =
                findViewById(R.id.tvNombreVecino);



        etMensaje =
                findViewById(R.id.etMensaje);



        btnEnviar =
                findViewById(R.id.btnEnviar);



        btnVolverHome =
                findViewById(R.id.btnVolverHome);



        listViewMensajes =
                findViewById(R.id.listViewMensajes);





        uidDestino =
                getIntent()
                        .getStringExtra("uidDestino");



        nombreDestino =
                getIntent()
                        .getStringExtra("nombreDestino");



        if(nombreDestino == null){

            nombreDestino = "Vecino";

        }



        tvNombreVecino.setText(
                "Conversando con "
                        + nombreDestino
        );





        mensajes = new ArrayList<>();


        adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        mensajes
                );


        listViewMensajes.setAdapter(adapter);





        mensajesRef =
                FirebaseDatabase.getInstance()
                        .getReference("chats")
                        .child(obtenerChatId())
                        .child("mensajes");





        cargarMensajes();





        btnEnviar.setOnClickListener(v -> {

            enviarMensaje();

        });





        btnVolverHome.setOnClickListener(v -> {


            Intent intent =
                    new Intent(
                            this,
                            HomeActivity.class
                    );


            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP
            );


            startActivity(intent);


            finish();


        });



    }







    private String obtenerChatId(){



        String uidActual =
                FirebaseAuth.getInstance()
                        .getCurrentUser()
                        .getUid();

        Log.d("CHAT", "UID ACTUAL: " + uidActual);


        if(uidActual.compareTo(uidDestino)<0){


            return uidActual+"_"+uidDestino;


        }else{


            return uidDestino+"_"+uidActual;


        }


    }









    private void cargarMensajes(){



        mensajesRef.addValueEventListener(

                new ValueEventListener() {


                    @Override
                    public void onDataChange(
                            @NonNull DataSnapshot snapshot) {



                        mensajes.clear();



                        String uidActual =
                                FirebaseAuth.getInstance()
                                        .getCurrentUser()
                                        .getUid();




                        for(DataSnapshot data :
                                snapshot.getChildren()){



                            Mensaje mensaje =
                                    data.getValue(
                                            Mensaje.class
                                    );



                            if(mensaje != null){



                                if(mensaje.getEmisor()
                                        .equals(uidActual)){



                                    mensajes.add(
                                            "Tú: "
                                                    + mensaje.getTexto()
                                    );


                                }else{


                                    mensajes.add(
                                            nombreDestino
                                                    + ": "
                                                    + mensaje.getTexto()
                                    );


                                }


                            }



                        }




                        adapter.notifyDataSetChanged();



                        if(mensajes.size()>0){

                            listViewMensajes
                                    .smoothScrollToPosition(
                                            mensajes.size()-1
                                    );

                        }



                    }





                    @Override
                    public void onCancelled(
                            @NonNull DatabaseError error) {



                    }


                });



    }









    private void enviarMensaje(){


        String texto =
                etMensaje.getText()
                        .toString()
                        .trim();



        if(texto.isEmpty()){


            Toast.makeText(
                    this,
                    "Escribe un mensaje",
                    Toast.LENGTH_SHORT
            ).show();


            return;

        }





        FirebaseAuth auth =
                FirebaseAuth.getInstance();



        String uidActual =
                auth.getCurrentUser()
                        .getUid();






        // =============================
        // GUARDAR MENSAJE
        // =============================


        String idMensaje =
                mensajesRef.push().getKey();



        Mensaje mensaje =
                new Mensaje(
                        texto,
                        uidActual,
                        System.currentTimeMillis()
                );



        mensajesRef
                .child(idMensaje)
                .setValue(mensaje);








        // =============================
        // GUARDAR BANDEJA DE CHATS
        // =============================


        DatabaseReference usuariosRef =
                FirebaseDatabase.getInstance()
                        .getReference("usuarios");



        DatabaseReference usuariosChatsRef =
                FirebaseDatabase.getInstance()
                        .getReference("usuariosChats");







        // Buscar nombre real del usuario que envía

        usuariosRef
                .child(uidActual)
                .addListenerForSingleValueEvent(
                        new ValueEventListener() {



                            @Override
                            public void onDataChange(
                                    @NonNull DataSnapshot snapshot) {



                                String nombreActual =
                                        snapshot.child("nombre")
                                                .getValue(String.class);




                                if(nombreActual == null ||
                                        nombreActual.trim().isEmpty()){


                                    nombreActual = "Usuario";

                                }





                                // =========================
                                // GUARDAR PARA EL EMISOR
                                // =========================


                                usuariosChatsRef
                                        .child(uidActual)
                                        .child(uidDestino)
                                        .setValue(nombreDestino);







                                // =========================
                                // GUARDAR PARA EL RECEPTOR
                                // =========================


                                usuariosChatsRef
                                        .child(uidDestino)
                                        .child(uidActual)
                                        .setValue(nombreActual);




                            }





                            @Override
                            public void onCancelled(
                                    @NonNull DatabaseError error) {


                            }


                        });







        etMensaje.setText("");

    }





}