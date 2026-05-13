package com.gabrielligabriel.trabajo_tp1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "PedidosComida.db";
    private static final int DATABASE_VERSION = 1;

    // Tabla usuarios
    private static final String TABLE_USUARIOS = "usuarios";
    private static final String COL_USER_ID = "id";
    private static final String COL_USER_NOMBRE = "nombre";
    private static final String COL_USER_EMAIL = "email";
    private static final String COL_USER_PASSWORD = "password";

    // Tabla productos
    private static final String TABLE_PRODUCTOS = "productos";
    private static final String COL_PROD_ID = "id";
    private static final String COL_PROD_NOMBRE = "nombre";
    private static final String COL_PROD_DESCRIPCION = "descripcion";
    private static final String COL_PROD_PRECIO = "precio";

    // Tabla pedidos
    private static final String TABLE_PEDIDOS = "pedidos";
    private static final String COL_PED_ID = "id";
    private static final String COL_PED_USER_ID = "usuario_id";
    private static final String COL_PED_FECHA = "fecha";
    private static final String COL_PED_TOTAL = "total";

    // Tabla detalle pedido
    private static final String TABLE_DETALLE_PEDIDO = "detalle_pedido";
    private static final String COL_DET_ID = "id";
    private static final String COL_DET_PEDIDO_ID = "pedido_id";
    private static final String COL_DET_PRODUCTO_ID = "producto_id";
    private static final String COL_DET_CANTIDAD = "cantidad";
    private static final String COL_DET_SUBTOTAL = "subtotal";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUsuarios = "CREATE TABLE " + TABLE_USUARIOS + " ("
                + COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_USER_NOMBRE + " TEXT NOT NULL, "
                + COL_USER_EMAIL + " TEXT NOT NULL UNIQUE, "
                + COL_USER_PASSWORD + " TEXT NOT NULL)";

        String createProductos = "CREATE TABLE " + TABLE_PRODUCTOS + " ("
                + COL_PROD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_PROD_NOMBRE + " TEXT NOT NULL, "
                + COL_PROD_DESCRIPCION + " TEXT, "
                + COL_PROD_PRECIO + " REAL NOT NULL)";

        String createPedidos = "CREATE TABLE " + TABLE_PEDIDOS + " ("
                + COL_PED_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_PED_USER_ID + " INTEGER NOT NULL, "
                + COL_PED_FECHA + " TEXT NOT NULL, "
                + COL_PED_TOTAL + " REAL NOT NULL, "
                + "FOREIGN KEY(" + COL_PED_USER_ID + ") REFERENCES " + TABLE_USUARIOS + "(" + COL_USER_ID + "))";

        String createDetalle = "CREATE TABLE " + TABLE_DETALLE_PEDIDO + " ("
                + COL_DET_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_DET_PEDIDO_ID + " INTEGER NOT NULL, "
                + COL_DET_PRODUCTO_ID + " INTEGER NOT NULL, "
                + COL_DET_CANTIDAD + " INTEGER NOT NULL, "
                + COL_DET_SUBTOTAL + " REAL NOT NULL, "
                + "FOREIGN KEY(" + COL_DET_PEDIDO_ID + ") REFERENCES " + TABLE_PEDIDOS + "(" + COL_PED_ID + "), "
                + "FOREIGN KEY(" + COL_DET_PRODUCTO_ID + ") REFERENCES " + TABLE_PRODUCTOS + "(" + COL_PROD_ID + "))";

        db.execSQL(createUsuarios);
        db.execSQL(createProductos);
        db.execSQL(createPedidos);
        db.execSQL(createDetalle);

        // Insertar productos de ejemplo
        insertarProductosIniciales(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DETALLE_PEDIDO);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PEDIDOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        onCreate(db);
    }

    private void insertarProductosIniciales(SQLiteDatabase db) {
        insertarProducto(db, "Hamburguesa Clásica", "Carne, lechuga, tomate, queso", 1500.0);
        insertarProducto(db, "Pizza Muzzarella", "Masa, salsa, muzzarella", 2000.0);
        insertarProducto(db, "Empanadas x6", "Carne cortada a cuchillo", 1800.0);
        insertarProducto(db, "Milanesa Napolitana", "Milanesa, jamón, queso, salsa", 2200.0);
        insertarProducto(db, "Papas Fritas", "Porción grande", 800.0);
        insertarProducto(db, "Gaseosa 500ml", "Coca-Cola, Sprite o Fanta", 500.0);
        insertarProducto(db, "Lomo Completo", "Lomo, jamón, queso, huevo, lechuga, tomate", 2500.0);
        insertarProducto(db, "Ensalada César", "Lechuga, pollo, parmesano, croutons", 1600.0);
    }

    private void insertarProducto(SQLiteDatabase db, String nombre, String descripcion, double precio) {
        ContentValues values = new ContentValues();
        values.put(COL_PROD_NOMBRE, nombre);
        values.put(COL_PROD_DESCRIPCION, descripcion);
        values.put(COL_PROD_PRECIO, precio);
        db.insert(TABLE_PRODUCTOS, null, values);
    }

    // --- USUARIOS ---

    public boolean registrarUsuario(String nombre, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USER_NOMBRE, nombre);
        values.put(COL_USER_EMAIL, email);
        values.put(COL_USER_PASSWORD, password);

        long result = db.insert(TABLE_USUARIOS, null, values);
        return result != -1;
    }

    public boolean verificarLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USUARIOS + " WHERE " + COL_USER_EMAIL + "=? AND " + COL_USER_PASSWORD + "=?",
                new String[]{email, password});
        boolean existe = cursor.getCount() > 0;
        cursor.close();
        return existe;
    }

    public int obtenerUsuarioId(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + COL_USER_ID + " FROM " + TABLE_USUARIOS + " WHERE " + COL_USER_EMAIL + "=?",
                new String[]{email});
        int id = -1;
        if (cursor.moveToFirst()) {
            id = cursor.getInt(0);
        }
        cursor.close();
        return id;
    }

    public String obtenerNombreUsuario(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT " + COL_USER_NOMBRE + " FROM " + TABLE_USUARIOS + " WHERE " + COL_USER_EMAIL + "=?",
                new String[]{email});
        String nombre = "";
        if (cursor.moveToFirst()) {
            nombre = cursor.getString(0);
        }
        cursor.close();
        return nombre;
    }

    public boolean existeEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_USUARIOS + " WHERE " + COL_USER_EMAIL + "=?",
                new String[]{email});
        boolean existe = cursor.getCount() > 0;
        cursor.close();
        return existe;
    }

    // --- PRODUCTOS ---

    public List<Producto> obtenerProductos() {
        List<Producto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTOS, null);

        if (cursor.moveToFirst()) {
            do {
                Producto p = new Producto(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getDouble(3));
                lista.add(p);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    // --- PEDIDOS ---

    public long crearPedido(int usuarioId, double total, List<ItemCarrito> items) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues pedidoValues = new ContentValues();
        pedidoValues.put(COL_PED_USER_ID, usuarioId);
        pedidoValues.put(COL_PED_FECHA, java.text.DateFormat.getDateTimeInstance().format(new java.util.Date()));
        pedidoValues.put(COL_PED_TOTAL, total);

        long pedidoId = db.insert(TABLE_PEDIDOS, null, pedidoValues);

        if (pedidoId != -1) {
            for (ItemCarrito item : items) {
                ContentValues detalleValues = new ContentValues();
                detalleValues.put(COL_DET_PEDIDO_ID, pedidoId);
                detalleValues.put(COL_DET_PRODUCTO_ID, item.getProducto().getId());
                detalleValues.put(COL_DET_CANTIDAD, item.getCantidad());
                detalleValues.put(COL_DET_SUBTOTAL, item.getSubtotal());
                db.insert(TABLE_DETALLE_PEDIDO, null, detalleValues);
            }
        }

        return pedidoId;
    }
}
