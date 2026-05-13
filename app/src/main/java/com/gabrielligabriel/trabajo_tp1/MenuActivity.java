package com.gabrielligabriel.trabajo_tp1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MenuActivity extends AppCompatActivity {

    private RecyclerView rvProductos;
    private TextView tvBienvenida, tvCarritoCount;
    private Button btnVerCarrito, btnCerrarSesion;
    private DatabaseHelper dbHelper;
    private ProductoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        dbHelper = new DatabaseHelper(this);

        tvBienvenida = findViewById(R.id.tvBienvenida);
        tvCarritoCount = findViewById(R.id.tvCarritoCount);
        rvProductos = findViewById(R.id.rvProductos);
        btnVerCarrito = findViewById(R.id.btnVerCarrito);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        // Mostrar nombre del usuario
        SharedPreferences prefs = getSharedPreferences("sesion", MODE_PRIVATE);
        String nombre = prefs.getString("nombre", "Usuario");
        tvBienvenida.setText("Hola, " + nombre + "!");

        // Configurar RecyclerView
        List<Producto> productos = dbHelper.obtenerProductos();
        asignarIconos(productos);
        adapter = new ProductoAdapter(productos, producto -> {
            Carrito.getInstance().agregarProducto(producto);
            actualizarContadorCarrito();
            Toast.makeText(this, producto.getNombre() + " agregado", Toast.LENGTH_SHORT).show();
        });

        rvProductos.setLayoutManager(new LinearLayoutManager(this));
        rvProductos.setAdapter(adapter);

        btnVerCarrito.setOnClickListener(v -> {
            startActivity(new Intent(MenuActivity.this, CarritoActivity.class));
        });

        btnCerrarSesion.setOnClickListener(v -> {
            getSharedPreferences("sesion", MODE_PRIVATE).edit().clear().apply();
            startActivity(new Intent(MenuActivity.this, LoginActivity.class));
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarContadorCarrito();
    }

    private void actualizarContadorCarrito() {
        int cantidad = Carrito.getInstance().getCantidadTotal();
        tvCarritoCount.setText("Carrito: " + cantidad + " items");
        tvCarritoCount.setVisibility(cantidad > 0 ? View.VISIBLE : View.GONE);
    }

    private void asignarIconos(List<Producto> productos) {
        int[] iconos = {
                R.drawable.ic_hamburguesa,
                R.drawable.ic_pizza,
                R.drawable.ic_empanada,
                R.drawable.ic_milanesa,
                R.drawable.ic_papas,
                R.drawable.ic_gaseosa,
                R.drawable.ic_lomo,
                R.drawable.ic_ensalada
        };
        for (int i = 0; i < productos.size() && i < iconos.length; i++) {
            productos.get(i).setIconoResId(iconos[i]);
        }
    }
}
