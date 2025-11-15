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

public class PatientsListActivity extends AppCompatActivity {

    RecyclerView rvPatients;
    LinearLayout layoutEmptyPatients;
    FloatingActionButton fabAddPatient;
    PacienteAdapter adapter;
    DBHelper dbHelper;
    List<Paciente> listaPacientes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patients_list);

        initViews();
        configurarToolbar();
        configurarFab();
        cargarPacientes();
    }

    public void initViews() {
        rvPatients = findViewById(R.id.rvPatients);
        layoutEmptyPatients = findViewById(R.id.layoutEmptyPatients);
        fabAddPatient = findViewById(R.id.fabAddPatient);

        // Configurar RecyclerView
        rvPatients.setLayoutManager(new LinearLayoutManager(this));
        rvPatients.setHasFixedSize(true);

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

    private void configurarFab() {
        fabAddPatient.setOnClickListener(v -> {
            Intent intent = new Intent(PatientsListActivity.this, AddPatientActivity.class);
            startActivity(intent);
        });
    }

    public void cargarPacientes() {
        // Obtener pacientes de la base de datos
        listaPacientes = dbHelper.obtenerTodosLosPacientes();

        if (listaPacientes.isEmpty()) {
            // Mostrar mensaje de lista vacía
            rvPatients.setVisibility(View.GONE);
            layoutEmptyPatients.setVisibility(View.VISIBLE);
        } else {
            // Mostrar lista
            rvPatients.setVisibility(View.VISIBLE);
            layoutEmptyPatients.setVisibility(View.GONE);

            // Configurar adaptador
            adapter = new PacienteAdapter(listaPacientes, new PacienteAdapter.OnPatientClickListener() {
                @Override
                public void onPatientClick(Paciente paciente) {
                    // Click en el item completo
                    mostrarDetallePaciente(paciente);
                }

                @Override
                public void onPatientOptionsClick(Paciente paciente) {
                    // Click en el botón de opciones
                    mostrarOpcionesPaciente(paciente);
                }
            });

            rvPatients.setAdapter(adapter);
        }
    }

    private void mostrarDetallePaciente(Paciente paciente) {
        String mensaje = "Paciente: " + paciente.getNombre() + " " + paciente.getApellido() +
                "\nCI: " + paciente.getCi() +
                "\nFecha Nacimiento: " + paciente.getFechaNacimiento() +
                "\nSexo: " + paciente.getSexo() +
                "\nDirección: " + paciente.getDireccion() +
                "\nTeléfono: " + paciente.getTelefono() +
                "\nCorreo: " + paciente.getCorreo();
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

    private void mostrarOpcionesPaciente(Paciente paciente) {
        // Aquí puedes abrir un menú de opciones (editar, eliminar, etc.)
        Toast.makeText(this, "Opciones de: " + paciente.getNombre(), Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar pacientes al volver a la activity
        cargarPacientes();
    }
}
