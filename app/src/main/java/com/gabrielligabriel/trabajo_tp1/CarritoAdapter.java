package com.gabrielligabriel.trabajo_tp1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CarritoAdapter extends RecyclerView.Adapter<CarritoAdapter.ViewHolder> {

    private List<ItemCarrito> items;
    private OnEliminarClickListener listener;

    public interface OnEliminarClickListener {
        void onEliminarClick(int position);
    }

    public CarritoAdapter(List<ItemCarrito> items, OnEliminarClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_carrito, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ItemCarrito item = items.get(position);
        holder.tvNombre.setText(item.getProducto().getNombre());
        holder.tvCantidad.setText("x" + item.getCantidad());
        holder.tvSubtotal.setText("$" + String.format("%.0f", item.getSubtotal()));
        holder.btnEliminar.setOnClickListener(v -> listener.onEliminarClick(position));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvCantidad, tvSubtotal;
        Button btnEliminar;

        ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvItemNombre);
            tvCantidad = itemView.findViewById(R.id.tvItemCantidad);
            tvSubtotal = itemView.findViewById(R.id.tvItemSubtotal);
            btnEliminar = itemView.findViewById(R.id.btnEliminarItem);
        }
    }
}
