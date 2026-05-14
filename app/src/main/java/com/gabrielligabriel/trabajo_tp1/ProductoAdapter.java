package com.gabrielligabriel.trabajo_tp1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    private List<Producto> productos;
    private OnProductoClickListener listener;

    public interface OnProductoClickListener {
        void onAgregarClick(Producto producto);
    }

    public ProductoAdapter(List<Producto> productos, OnProductoClickListener listener) {
        this.productos = productos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_producto, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Producto producto = productos.get(position);
        holder.tvNombre.setText(producto.getNombre());
        holder.tvDescripcion.setText(producto.getDescripcion());
        holder.tvPrecio.setText("$" + String.format("%.0f", producto.getPrecio()));

        if (producto.getIconoResId() != 0) {
            holder.ivIcono.setImageResource(producto.getIconoResId());
            holder.ivIcono.setVisibility(View.VISIBLE);
        } else {
            holder.ivIcono.setVisibility(View.GONE);
        }

        holder.btnAgregar.setOnClickListener(v -> listener.onAgregarClick(producto));
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivIcono;
        TextView tvNombre, tvDescripcion, tvPrecio;
        Button btnAgregar;

        ViewHolder(View itemView) {
            super(itemView);
            ivIcono = itemView.findViewById(R.id.ivProductoIcono);
            tvNombre = itemView.findViewById(R.id.tvProductoNombre);
            tvDescripcion = itemView.findViewById(R.id.tvProductoDescripcion);
            tvPrecio = itemView.findViewById(R.id.tvProductoPrecio);
            btnAgregar = itemView.findViewById(R.id.btnAgregarCarrito);
        }
    }
}
