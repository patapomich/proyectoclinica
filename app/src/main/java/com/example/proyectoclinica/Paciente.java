package com.example.proyectoclinica;

public class Paciente {

    private int id;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String ci;
    private String sexo;
    private String direccion;
    private String telefono;
    private String correo;

    // Constructor para cuando se recupera de la base de datos (con ID)
    public Paciente(int id, String nombre, String apellido, String fechaNacimiento, String ci,
                    String sexo, String direccion, String telefono, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.ci = ci;
        this.sexo = sexo;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Constructor para cuando se crea un nuevo paciente (sin ID, ya que es AUTOINCREMENT)
    public Paciente(String nombre, String apellido, String fechaNacimiento, String ci,
                    String sexo, String direccion, String telefono, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.ci = ci;
        this.sexo = sexo;
        this.direccion = direccion;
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

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getCi() {
        return ci;
    }

    public String getSexo() {
        return sexo;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    // Setters (si son necesarios)
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (CI: " + ci + ")";
    }
}
