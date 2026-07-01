package com.example.vecilink;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vecilink.adapters.NotificationAdapter;
import com.example.vecilink.models.Notification;

import java.util.ArrayList;

public class NotificationsActivity
        extends AppCompatActivity {

    private Toolbar toolbar;
    private RecyclerView recyclerView;

    private Button btnBackHomeNotifications;
    private Button btnProfileNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(
                R.layout.activity_notifications
        );

        toolbar =
                findViewById(
                        R.id.toolbarNotifications
                );

        setSupportActionBar(toolbar);

        getSupportActionBar()
                .setDisplayHomeAsUpEnabled(true);

        recyclerView =
                findViewById(
                        R.id.recyclerNotifications
                );

        btnBackHomeNotifications =
                findViewById(
                        R.id.btnBackHomeNotifications
                );

        btnProfileNotifications =
                findViewById(
                        R.id.btnProfileNotifications
                );

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this)
        );

        ArrayList<Notification> lista =
                new ArrayList<>();

        lista.add(
                new Notification(
                        "Nueva publicación",
                        "Juan Pérez publicó un taladro."
                )
        );

        lista.add(
                new Notification(
                        "Mensaje recibido",
                        "María Gómez respondió tu chat."
                )
        );

        lista.add(
                new Notification(
                        "Vecino cercano",
                        "Carlos se unió a tu zona."
                )
        );

        NotificationAdapter adapter =
                new NotificationAdapter(lista);

        recyclerView.setAdapter(adapter);

        btnBackHomeNotifications
                .setOnClickListener(v -> {

                    startActivity(
                            new Intent(
                                    this,
                                    HomeActivity.class
                            )
                    );

                    finish();
                });

        btnProfileNotifications
                .setOnClickListener(v -> {

                    startActivity(
                            new Intent(
                                    this,
                                    ProfileActivity.class
                            )
                    );
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}