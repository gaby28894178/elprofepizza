package com.gabrielligabriel.trabajo_tp1;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private int iconoResId;

    public Producto(int id, String nombre, String descripcion, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.iconoResId = 0;
    }

    public Producto(int id, String nombre, String descripcion, double precio, int iconoResId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.iconoResId = iconoResId;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public int getIconoResId() { return iconoResId; }
    public void setIconoResId(int iconoResId) { this.iconoResId = iconoResId; }
}
