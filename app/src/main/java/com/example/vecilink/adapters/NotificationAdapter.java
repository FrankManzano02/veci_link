package com.example.vecilink.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vecilink.R;
import com.example.vecilink.models.Notification;

import java.util.ArrayList;

public class NotificationAdapter
        extends RecyclerView.Adapter<NotificationAdapter.ViewHolder> {

    private ArrayList<Notification> lista;

    public NotificationAdapter(ArrayList<Notification> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(
                        R.layout.item_notification,
                        parent,
                        false
                );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Notification n = lista.get(position);

        holder.tvTitle.setText(n.getTitulo());
        holder.tvMessage.setText(n.getMensaje());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvTitle;
        TextView tvMessage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle =
                    itemView.findViewById(
                            R.id.tvNotificationTitle);

            tvMessage =
                    itemView.findViewById(
                            R.id.tvNotificationMessage);
        }
    }
}