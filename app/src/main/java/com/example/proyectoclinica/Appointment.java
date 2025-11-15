package com.example.proyectoclinica;

public class Appointment {
    private int id;
    private String nombrePaciente;
    private String nombreDoctor;
    private String fechaCita;
    private String horaCita;
    private String motivo;

    // Constructor completo
    public Appointment(int id, String nombrePaciente, String nombreDoctor,
                       String fechaCita, String horaCita, String motivo) {
        this.id = id;
        this.nombrePaciente = nombrePaciente;
        this.nombreDoctor = nombreDoctor;
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
        this.motivo = motivo;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombrePaciente() {
        return nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getNombreDoctor() {
        return nombreDoctor;
    }

    public void setNombreDoctor(String nombreDoctor) {
        this.nombreDoctor = nombreDoctor;
    }

    public String getFechaCita() {
        return fechaCita;
    }

    public void setFechaCita(String fechaCita) {
        this.fechaCita = fechaCita;
    }

    public String getHoraCita() {
        return horaCita;
    }

    public void setHoraCita(String horaCita) {
        this.horaCita = horaCita;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "id=" + id +
                ", paciente='" + nombrePaciente + '\'' +
                ", doctor='" + nombreDoctor + '\'' +
                ", fecha='" + fechaCita + '\'' +
                '}';
    }
}