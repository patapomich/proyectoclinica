package com.example.proyectoclinica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PacienteAdapter extends RecyclerView.Adapter<PacienteAdapter.PatientViewHolder> {

    private List<Paciente> listaPacientes;
    private OnPatientClickListener listener;

    public interface OnPatientClickListener {
        void onPatientClick(Paciente paciente);
        void onPatientOptionsClick(Paciente paciente);
    }

    public PacienteAdapter(List<Paciente> listaPacientes, OnPatientClickListener listener) {
        this.listaPacientes = listaPacientes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PatientViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_patient, parent, false);
        return new PatientViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PatientViewHolder holder, int position) {
        Paciente paciente = listaPacientes.get(position);
        holder.tvPatientName.setText(paciente.getNombre() + " " + paciente.getApellido());
        holder.tvPatientCI.setText("CI: " + paciente.getCi());
        holder.tvPatientPhone.setText("Tel: " + paciente.getTelefono());

        holder.itemView.setOnClickListener(v -> listener.onPatientClick(paciente));
        holder.btnPatientOptions.setOnClickListener(v -> listener.onPatientOptionsClick(paciente));
    }

    @Override
    public int getItemCount() {
        return listaPacientes.size();
    }

    public static class PatientViewHolder extends RecyclerView.ViewHolder {
        TextView tvPatientName, tvPatientCI, tvPatientPhone;
        ImageButton btnPatientOptions;

        public PatientViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPatientName = itemView.findViewById(R.id.tvPatientName);
            tvPatientCI = itemView.findViewById(R.id.tvPatientCI);
            tvPatientPhone = itemView.findViewById(R.id.tvPatientPhone);
            btnPatientOptions = itemView.findViewById(R.id.btnPatientOptions);
        }
    }

    // Método para actualizar la lista de pacientes
    public void updatePatients(List<Paciente> newPatients) {
        this.listaPacientes = newPatients;
        notifyDataSetChanged();
    }
}
