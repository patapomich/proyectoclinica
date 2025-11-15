package com.example.proyectoclinica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.AppointmentViewHolder> {

    private List<Appointment> listaAppointments;
    private OnAppointmentClickListener listener;

    public interface OnAppointmentClickListener {
        void onAppointmentClick(Appointment appointment);
        void onAppointmentOptionsClick(Appointment appointment);
    }

    public AppointmentAdapter(List<Appointment> listaAppointments, OnAppointmentClickListener listener) {
        this.listaAppointments = listaAppointments;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AppointmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_appointment, parent, false);
        return new AppointmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentViewHolder holder, int position) {
        Appointment cita = listaAppointments.get(position);

        holder.tvAppointmentDate.setText(cita.getFechaCita());
        holder.tvAppointmentTime.setText(cita.getHoraCita());
        holder.tvAppointmentPatient.setText(cita.getNombrePaciente());
        holder.tvAppointmentDoctor.setText(cita.getNombreDoctor());
        holder.tvAppointmentReason.setText(cita.getMotivo());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAppointmentClick(cita);
            }
        });

        holder.btnAppointmentOptions.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAppointmentOptionsClick(cita);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaAppointments.size();
    }

    public void actualizarLista(List<Appointment> nuevaLista) {
        this.listaAppointments = nuevaLista;
        notifyDataSetChanged();
    }

    static class AppointmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvAppointmentDate, tvAppointmentTime, tvAppointmentPatient;
        TextView tvAppointmentDoctor, tvAppointmentReason;
        ImageButton btnAppointmentOptions;

        public AppointmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAppointmentDate = itemView.findViewById(R.id.tvAppointmentDate);
            tvAppointmentTime = itemView.findViewById(R.id.tvAppointmentTime);
            tvAppointmentPatient = itemView.findViewById(R.id.tvAppointmentPatient);
            tvAppointmentDoctor = itemView.findViewById(R.id.tvAppointmentDoctor);
            tvAppointmentReason = itemView.findViewById(R.id.tvAppointmentReason);
            btnAppointmentOptions = itemView.findViewById(R.id.btnAppointmentOptions);
        }
    }
}