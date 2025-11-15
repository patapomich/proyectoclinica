package com.example.proyectoclinica;

public class Doctor {

    private int id;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String matricula;
    private String telefono;
    private String correo;

    // Constructor para cuando se recupera de la base de datos (con ID)
    public Doctor(int id, String nombre, String apellido, String especialidad, String matricula, String telefono, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.matricula = matricula;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Constructor para cuando se crea un nuevo doctor (sin ID, ya que es AUTOINCREMENT)
    public Doctor(String nombre, String apellido, String especialidad, String matricula, String telefono, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.especialidad = especialidad;
        this.matricula = matricula;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    // Setters (si son necesarios, aunque para un modelo de datos simple, los getters suelen ser suficientes)
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "Dr. " + nombre + " " + apellido + " (" + especialidad + ")";
    }
}
