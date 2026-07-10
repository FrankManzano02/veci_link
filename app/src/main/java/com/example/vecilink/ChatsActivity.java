package com.example.vecilink;


import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;


public class ChatsActivity extends AppCompatActivity {



    private Toolbar toolbarChats;

    private ListView listViewChats;


    private ArrayList<String> nombresChats;

    private ArrayList<String> idsUsuarios;


    private ArrayAdapter<String> adapter;


    private DatabaseReference chatsRef;




    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_chats);



        toolbarChats =
                findViewById(R.id.toolbarChats);



        setSupportActionBar(toolbarChats);



        if(getSupportActionBar()!=null){

            getSupportActionBar()
                    .setDisplayHomeAsUpEnabled(true);

        }



        listViewChats =
                findViewById(R.id.listViewChats);




        nombresChats =
                new ArrayList<>();


        idsUsuarios =
                new ArrayList<>();




        adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        nombresChats
                );



        listViewChats.setAdapter(adapter);





        String uidActual =
                FirebaseAuth.getInstance()
                        .getCurrentUser()
                        .getUid();




        chatsRef =
                FirebaseDatabase.getInstance()
                        .getReference("usuariosChats")
                        .child(uidActual);





        cargarChats();





        listViewChats.setOnItemClickListener(
                (parent, view, position, id) -> {



                    Intent intent =
                            new Intent(
                                    ChatsActivity.this,
                                    ChatActivity.class
                            );



                    intent.putExtra(
                            "uidDestino",
                            idsUsuarios.get(position)
                    );



                    intent.putExtra(
                            "nombreDestino",
                            nombresChats.get(position)
                    );



                    startActivity(intent);


                });



    }





    private void cargarChats(){



        chatsRef.addValueEventListener(

                new ValueEventListener() {


                    @Override
                    public void onDataChange(
                            @NonNull DataSnapshot snapshot) {



                        nombresChats.clear();

                        idsUsuarios.clear();




                        for(DataSnapshot data :
                                snapshot.getChildren()) {



                            String uidUsuario =
                                    data.getKey();



                            String nombre =
                                    data.getValue(
                                            String.class
                                    );



                            idsUsuarios.add(
                                    uidUsuario
                            );



                            nombresChats.add(
                                    nombre
                            );


                        }




                        adapter.notifyDataSetChanged();



                    }




                    @Override
                    public void onCancelled(
                            @NonNull DatabaseError error) {



                    }


                });



    }




    @Override
    public boolean onSupportNavigateUp(){

        finish();

        return true;

    }


}