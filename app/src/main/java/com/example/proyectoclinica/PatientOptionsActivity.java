package com.example.proyectoclinica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class PatientOptionsActivity extends AppCompatActivity {
    MaterialButton btnViewPatients,btnAddPatient;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_patient_options);

        initViews();
        configurarIntents();

    }

    public void initViews(){
        btnViewPatients = findViewById(R.id.btnViewPatients);
        btnAddPatient = findViewById(R.id.btnAddPatient);
        toolbar = findViewById(R.id.toolbar);
    }

    public void configurarIntents(){
        btnAddPatient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PatientOptionsActivity.this, AddPatientActivity.class);
                startActivity(intent);
            }
        });

        btnViewPatients.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PatientOptionsActivity.this, PatientsListActivity.class);
                startActivity(intent);
            }
        });

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PatientOptionsActivity.this, MenuActivity.class);
                startActivity(intent);
            }
        });
    }
}