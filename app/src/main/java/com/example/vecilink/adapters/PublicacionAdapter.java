package com.example.vecilink.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vecilink.ChatActivity;
import com.example.vecilink.PostActivity;
import com.example.vecilink.R;
import com.example.vecilink.models.Publicacion;

import java.util.ArrayList;

public class PublicacionAdapter
        extends RecyclerView.Adapter<PublicacionAdapter.ViewHolder> {

    private Context context;
    private ArrayList<Publicacion> listaPublicaciones;

    public PublicacionAdapter(
            Context context,
            ArrayList<Publicacion> listaPublicaciones) {

        this.context = context;
        this.listaPublicaciones = listaPublicaciones;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(
                        R.layout.item_publicacion,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Publicacion publicacion =
                listaPublicaciones.get(position);

        holder.tvTitulo.setText(
                publicacion.getTitulo()
        );

        holder.tvDescripcion.setText(
                publicacion.getDescripcion()
        );

        holder.tvUsuario.setText(
                publicacion.getUsuario()
        );

        holder.tvUbicacion.setText(
                "📍 " + publicacion.getUbicacion()
        );

        // Ver detalle
        holder.btnVerDetalle.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    PostActivity.class
            );

            intent.putExtra(
                    "titulo",
                    publicacion.getTitulo()
            );

            intent.putExtra(
                    "descripcion",
                    publicacion.getDescripcion()
            );

            intent.putExtra(
                    "usuario",
                    publicacion.getUsuario()
            );

            intent.putExtra(
                    "ubicacion",
                    publicacion.getUbicacion()
            );

            context.startActivity(intent);
        });

        // Contactar vecino
        holder.btnContactar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    ChatActivity.class
            );

            intent.putExtra(
                    "usuario",
                    publicacion.getUsuario()
            );

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listaPublicaciones.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvTitulo;
        TextView tvDescripcion;
        TextView tvUsuario;
        TextView tvUbicacion;

        Button btnVerDetalle;
        Button btnContactar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitulo =
                    itemView.findViewById(R.id.tvTitulo);

            tvDescripcion =
                    itemView.findViewById(R.id.tvDescripcion);

            tvUsuario =
                    itemView.findViewById(R.id.tvUsuario);

            tvUbicacion =
                    itemView.findViewById(R.id.tvUbicacion);

            btnVerDetalle =
                    itemView.findViewById(R.id.btnVerDetalle);

            btnContactar =
                    itemView.findViewById(R.id.btnContactar);
        }
    }
}