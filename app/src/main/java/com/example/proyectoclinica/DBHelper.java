package com.example.proyectoclinica;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "clinica.db";
    private static final int DATABASE_VERSION = 2;

    // Nombres de tablas
    private static final String TABLE_USUARIOS = "usuarios";
    private static final String TABLE_DOCTORES = "doctores";
    private static final String TABLE_PACIENTES = "pacientes";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Crear tablas con la estructura que tenías
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabla usuarios
        db.execSQL("CREATE TABLE " + TABLE_USUARIOS + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "apellido TEXT," +
                "correo TEXT," +
                "telefono TEXT," +
                "fecha_de_nacimiento TEXT," +
                "contraseña TEXT," +
                "verificado INTEGER DEFAULT 0" +
                ")");

        // Tabla doctores
        db.execSQL("CREATE TABLE " + TABLE_DOCTORES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "apellido TEXT," +
                "especialidad TEXT," +
                "matricula TEXT," +
                "telefono TEXT," +
                "correo TEXT" +
                ")");

        // Tabla pacientes
        db.execSQL("CREATE TABLE " + TABLE_PACIENTES + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nombre TEXT," +
                "apellido TEXT," +
                "fechaNacimiento TEXT," +
                "ci TEXT," +
                "sexo TEXT," +
                "direccion TEXT," +
                "telefono TEXT," +
                "correo TEXT" +
                ")");

        db.execSQL("CREATE TABLE citas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "id_paciente INTEGER," +
                "id_doctor INTEGER," +
                "fecha_cita TEXT," +
                "hora_cita TEXT," +
                "motivo TEXT," +
                "FOREIGN KEY(id_paciente) REFERENCES pacientes(id)," +
                "FOREIGN KEY(id_doctor) REFERENCES doctores(id)" +
                ")");


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DOCTORES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PACIENTES);
        db.execSQL("DROP TABLE IF EXISTS citas");
        onCreate(db);
    }

    // --- Métodos para Usuarios ---

    public boolean insertarUsuario(String nombre, String apellido, String correo, String telefono, String fecha_de_nacimiento, String contraseña) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("apellido", apellido);
        valores.put("correo", correo);
        valores.put("telefono", telefono);
        valores.put("fecha_de_nacimiento", fecha_de_nacimiento);
        valores.put("contraseña", contraseña);

        long resultado = db.insert(TABLE_USUARIOS, null, valores);
        db.close();
        return resultado != -1;
    }

    public Cursor verificarUsuario(String correo, String contraseña) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USUARIOS + " WHERE correo = ? AND contraseña = ?", new String[]{correo, contraseña});
        return cursor;
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USUARIOS, null);

        if (cursor.moveToFirst()) {
            do {
                Usuario usuario = new Usuario(
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                        cursor.getString(cursor.getColumnIndexOrThrow("correo")),
                        cursor.getString(cursor.getColumnIndexOrThrow("telefono")),
                        cursor.getString(cursor.getColumnIndexOrThrow("fecha_de_nacimiento")),
                        cursor.getString(cursor.getColumnIndexOrThrow("contraseña"))
                );
                lista.add(usuario);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    // --- Métodos para Doctores ---

    public boolean insertarDoctor(String nombre, String apellido, String especialidad,
                                  String matricula, String telefono, String correo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("apellido", apellido);
        valores.put("especialidad", especialidad);
        valores.put("matricula", matricula);
        valores.put("telefono", telefono);
        valores.put("correo", correo);

        long resultado = db.insert(TABLE_DOCTORES, null, valores);
        db.close();
        return resultado != -1;
    }

    public List<Doctor> obtenerTodosLosDoctores() {
        List<Doctor> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_DOCTORES, null);
        if (cursor.moveToFirst()) {
            do {
                Doctor doctor = new Doctor(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                        cursor.getString(cursor.getColumnIndexOrThrow("especialidad")),
                        cursor.getString(cursor.getColumnIndexOrThrow("matricula")),
                        cursor.getString(cursor.getColumnIndexOrThrow("telefono")),
                        cursor.getString(cursor.getColumnIndexOrThrow("correo"))
                );
                lista.add(doctor);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    // --- Métodos para Pacientes ---

    public boolean insertarPaciente(String nombre, String apellido, String fechaNacimiento, String ci,
                                    String sexo, String direccion, String telefono, String correo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("nombre", nombre);
        valores.put("apellido", apellido);
        valores.put("fechaNacimiento", fechaNacimiento);
        valores.put("ci", ci);
        valores.put("sexo", sexo);
        valores.put("direccion", direccion);
        valores.put("telefono", telefono);
        valores.put("correo", correo);

        long resultado = db.insert(TABLE_PACIENTES, null, valores);
        db.close();
        return resultado != -1;
    }

    public List<Paciente> obtenerTodosLosPacientes() {
        List<Paciente> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PACIENTES, null);

        if (cursor.moveToFirst()) {
            do {
                Paciente paciente = new Paciente(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                        cursor.getString(cursor.getColumnIndexOrThrow("apellido")),
                        cursor.getString(cursor.getColumnIndexOrThrow("fechaNacimiento")),
                        cursor.getString(cursor.getColumnIndexOrThrow("ci")),
                        cursor.getString(cursor.getColumnIndexOrThrow("sexo")),
                        cursor.getString(cursor.getColumnIndexOrThrow("direccion")),
                        cursor.getString(cursor.getColumnIndexOrThrow("telefono")),
                        cursor.getString(cursor.getColumnIndexOrThrow("correo"))
                );
                lista.add(paciente);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    // --- Métodos para Citas ---

    public boolean insertarCita(int idPaciente, int idDoctor, String fechaCita,
                                String horaCita, String motivo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues valores = new ContentValues();
        valores.put("id_paciente", idPaciente);
        valores.put("id_doctor", idDoctor);
        valores.put("fecha_cita", fechaCita);
        valores.put("hora_cita", horaCita);
        valores.put("motivo", motivo);

        long resultado = db.insert("citas", null, valores);
        db.close();
        return resultado != -1;
    }

    public List<Appointment> obtenerTodasLasCitas() {
        List<Appointment> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        // Query con JOIN para obtener nombres de paciente y doctor
        String query = "SELECT c.id, c.fecha_cita, c.hora_cita, c.motivo, " +
                "p.nombre || ' ' || p.apellido as nombre_paciente, " +
                "d.nombre || ' ' || d.apellido as nombre_doctor " +
                "FROM citas c " +
                "INNER JOIN pacientes p ON c.id_paciente = p.id " +
                "INNER JOIN doctores d ON c.id_doctor = d.id " +
                "ORDER BY c.fecha_cita DESC, c.hora_cita DESC";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Appointment cita = new Appointment(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre_paciente")),
                        cursor.getString(cursor.getColumnIndexOrThrow("nombre_doctor")),
                        cursor.getString(cursor.getColumnIndexOrThrow("fecha_cita")),
                        cursor.getString(cursor.getColumnIndexOrThrow("hora_cita")),
                        cursor.getString(cursor.getColumnIndexOrThrow("motivo"))
                );
                lista.add(cita);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }

    // Métodos auxiliares para los dropdowns
    public List<Paciente> obtenerPacientesParaDropdown() {
        return obtenerTodosLosPacientes();
    }

    public List<Doctor> obtenerDoctoresParaDropdown() {
        return obtenerTodosLosDoctores();
    }
}
