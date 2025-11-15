package com.example.proyectoclinica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DoctorAdapter extends RecyclerView.Adapter<DoctorAdapter.DoctorViewHolder> {

    private List<Doctor> listaDoctores;
    private OnDoctorClickListener listener;

    public interface OnDoctorClickListener {
        void onDoctorClick(Doctor doctor);
        void onDoctorOptionsClick(Doctor doctor);
    }

    public DoctorAdapter(List<Doctor> listaDoctores, OnDoctorClickListener listener) {
        this.listaDoctores = listaDoctores;
        this.listener = listener;
    }

    @NonNull
    @Override
    public DoctorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_doctor, parent, false);
        return new DoctorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoctorViewHolder holder, int position) {
        Doctor doctor = listaDoctores.get(position);
        holder.tvDoctorName.setText("Dr. " + doctor.getNombre() + " " + doctor.getApellido());
        holder.tvDoctorSpecialty.setText(doctor.getEspecialidad());
        holder.tvDoctorLicense.setText("Mat: " + doctor.getMatricula());

        holder.itemView.setOnClickListener(v -> listener.onDoctorClick(doctor));
        holder.btnDoctorOptions.setOnClickListener(v -> listener.onDoctorOptionsClick(doctor));
    }

    @Override
    public int getItemCount() {
        return listaDoctores.size();
    }

    // Método para actualizar la lista de doctores
    public void updateDoctors(List<Doctor> newDoctors) {
        this.listaDoctores = newDoctors;
        notifyDataSetChanged();
    }

    public static class DoctorViewHolder extends RecyclerView.ViewHolder {
        TextView tvDoctorName, tvDoctorSpecialty, tvDoctorLicense;
        ImageButton btnDoctorOptions;

        public DoctorViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDoctorName = itemView.findViewById(R.id.tvDoctorName);
            tvDoctorSpecialty = itemView.findViewById(R.id.tvDoctorSpecialty);
            tvDoctorLicense = itemView.findViewById(R.id.tvDoctorLicense);
            btnDoctorOptions = itemView.findViewById(R.id.btnDoctorOptions);
        }
    }


}
