package com.example.proyectoclinica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class DoctorsListActivity extends AppCompatActivity {

    RecyclerView rvDoctors;
    LinearLayout layoutEmptyDoctors;
    FloatingActionButton fabAddDoctor;
    DoctorAdapter adapter;
    DBHelper dbHelper;
    List<Doctor> listaDoctores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctors_list);

        initViews();
        configurarToolbar();
        cargarDoctores();
    }

    public void initViews() {
        rvDoctors = findViewById(R.id.rvDoctors);
        layoutEmptyDoctors = findViewById(R.id.layoutEmptyDoctors);
        fabAddDoctor = findViewById(R.id.fabAddDoctor);

        // Configurar RecyclerView
        rvDoctors.setLayoutManager(new LinearLayoutManager(this));
        rvDoctors.setHasFixedSize(true);

        // Inicializar base de datos
        dbHelper = new DBHelper(this);
    }

    public void configurarToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Configurar botón de retroceso
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        toolbar.setNavigationOnClickListener(v -> finish());
    }

    public void cargarDoctores() {
        // Obtener doctores de la base de datos
        listaDoctores = dbHelper.obtenerTodosLosDoctores();

        if (listaDoctores.isEmpty()) {
            // Mostrar mensaje de lista vacía
            rvDoctors.setVisibility(View.GONE);
            layoutEmptyDoctors.setVisibility(View.VISIBLE);
        } else {
            // Mostrar lista
            rvDoctors.setVisibility(View.VISIBLE);
            layoutEmptyDoctors.setVisibility(View.GONE);

            // Configurar adaptador
            adapter = new DoctorAdapter(listaDoctores, new DoctorAdapter.OnDoctorClickListener() {
                @Override
                public void onDoctorClick(Doctor doctor) {
                    // Click en el item completo
                    mostrarDetalleDoctor(doctor);
                }

                @Override
                public void onDoctorOptionsClick(Doctor doctor) {
                    // Click en el botón de opciones
                    mostrarOpcionesDoctor(doctor);
                }
            });

            rvDoctors.setAdapter(adapter);
        }
    }

    private void mostrarDetalleDoctor(Doctor doctor) {
        String mensaje = "Doctor: " + doctor.getNombre() + " " + doctor.getApellido() +
                "\nEspecialidad: " + doctor.getEspecialidad() +
                "\nMatrícula: " + doctor.getMatricula() +
                "\nTeléfono: " + doctor.getTelefono() +
                "\nCorreo: " + doctor.getCorreo();
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

    private void mostrarOpcionesDoctor(Doctor doctor) {
        // Aquí puedes abrir un menú de opciones (editar, eliminar, etc.)
        Toast.makeText(this, "Opciones de: Dr. " + doctor.getNombre(), Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar doctores al volver a la activity
        cargarDoctores();
    }
}
