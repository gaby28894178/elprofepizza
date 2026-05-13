package com.gabrielligabriel.trabajo_tp1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class CarritoActivity extends AppCompatActivity {

    private RecyclerView rvCarrito;
    private TextView tvTotal;
    private Button btnConfirmarPedido, btnVolver;
    private CarritoAdapter adapter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        dbHelper = new DatabaseHelper(this);

        rvCarrito = findViewById(R.id.rvCarrito);
        tvTotal = findViewById(R.id.tvTotal);
        btnConfirmarPedido = findViewById(R.id.btnConfirmarPedido);
        btnVolver = findViewById(R.id.btnVolver);

        adapter = new CarritoAdapter(Carrito.getInstance().getItems(), position -> {
            Carrito.getInstance().eliminarItem(position);
            adapter.notifyDataSetChanged();
            actualizarTotal();
        });

        rvCarrito.setLayoutManager(new LinearLayoutManager(this));
        rvCarrito.setAdapter(adapter);

        actualizarTotal();

        btnConfirmarPedido.setOnClickListener(v -> confirmarPedido());
        btnVolver.setOnClickListener(v -> finish());
    }

    private void actualizarTotal() {
        double total = Carrito.getInstance().getTotal();
        tvTotal.setText("Total: $" + String.format("%.0f", total));

        btnConfirmarPedido.setEnabled(!Carrito.getInstance().estaVacio());
    }

    private void confirmarPedido() {
        if (Carrito.getInstance().estaVacio()) {
            Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Confirmar Pedido")
                .setMessage("Total: $" + String.format("%.0f", Carrito.getInstance().getTotal()) + "\n¿Confirmar pedido?")
                .setPositiveButton("Confirmar", (dialog, which) -> {
                    SharedPreferences prefs = getSharedPreferences("sesion", MODE_PRIVATE);
                    int usuarioId = prefs.getInt("usuario_id", -1);

                    long pedidoId = dbHelper.crearPedido(
                            usuarioId,
                            Carrito.getInstance().getTotal(),
                            Carrito.getInstance().getItems());

                    if (pedidoId != -1) {
                        Toast.makeText(this, "Pedido #" + pedidoId + " realizado con éxito!", Toast.LENGTH_LONG).show();
                        Carrito.getInstance().vaciar();
                        adapter.notifyDataSetChanged();
                        actualizarTotal();
                        finish();
                    } else {
                        Toast.makeText(this, "Error al crear el pedido", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
