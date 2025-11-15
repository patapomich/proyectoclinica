package com.example.proyectoclinica;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AppointmentsListActivity extends AppCompatActivity {

    RecyclerView rvAppointments;
    LinearLayout layoutEmptyAppointments;
    AppointmentAdapter adapter;
    DBHelper dbHelper;
    List<Appointment> listaAppointments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointments_list);

        initViews();
        configurarToolbar();
        cargarAppointments();
    }

    public void initViews() {
        rvAppointments = findViewById(R.id.rvAppointments);
        layoutEmptyAppointments = findViewById(R.id.layoutEmptyAppointments);

        rvAppointments.setLayoutManager(new LinearLayoutManager(this));
        rvAppointments.setHasFixedSize(true);

        dbHelper = new DBHelper(this);
    }

    public void configurarToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        toolbar.setNavigationOnClickListener(v -> finish());
    }

    public void cargarAppointments() {
        listaAppointments = dbHelper.obtenerTodasLasCitas();

        if (listaAppointments.isEmpty()) {
            rvAppointments.setVisibility(View.GONE);
            layoutEmptyAppointments.setVisibility(View.VISIBLE);
        } else {
            rvAppointments.setVisibility(View.VISIBLE);
            layoutEmptyAppointments.setVisibility(View.GONE);

            adapter = new AppointmentAdapter(listaAppointments, new AppointmentAdapter.OnAppointmentClickListener() {
                @Override
                public void onAppointmentClick(Appointment appointment) {
                    mostrarDetalleCita(appointment);
                }

                @Override
                public void onAppointmentOptionsClick(Appointment appointment) {
                    mostrarOpcionesCita(appointment);
                }
            });

            rvAppointments.setAdapter(adapter);
        }
    }

    private void mostrarDetalleCita(Appointment cita) {
        String mensaje = "Cita:\n" +
                "Paciente: " + cita.getNombrePaciente() + "\n" +
                "Doctor: " + cita.getNombreDoctor() + "\n" +
                "Fecha: " + cita.getFechaCita() + " " + cita.getHoraCita();
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

    private void mostrarOpcionesCita(Appointment cita) {
        Toast.makeText(this, "Opciones de cita", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarAppointments();
    }
}