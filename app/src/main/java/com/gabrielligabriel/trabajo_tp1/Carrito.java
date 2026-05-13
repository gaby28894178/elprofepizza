package com.gabrielligabriel.trabajo_tp1;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private static Carrito instance;
    private List<ItemCarrito> items;

    private Carrito() {
        items = new ArrayList<>();
    }

    public static Carrito getInstance() {
        if (instance == null) {
            instance = new Carrito();
        }
        return instance;
    }

    public void agregarProducto(Producto producto) {
        for (ItemCarrito item : items) {
            if (item.getProducto().getId() == producto.getId()) {
                item.setCantidad(item.getCantidad() + 1);
                return;
            }
        }
        items.add(new ItemCarrito(producto, 1));
    }

    public void eliminarItem(int position) {
        if (position >= 0 && position < items.size()) {
            items.remove(position);
        }
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getCantidadTotal() {
        int cantidad = 0;
        for (ItemCarrito item : items) {
            cantidad += item.getCantidad();
        }
        return cantidad;
    }

    public void vaciar() {
        items.clear();
    }

    public boolean estaVacio() {
        return items.isEmpty();
    }
}
