package com.example.proyectoclinica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class MenuActivity extends AppCompatActivity {
    MaterialCardView cardAddPatient, cardAddDoctor, cardScheduleAppointment, cardViewUsers, cardHospitalsMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);

        initViews();
        configurarIntents();
    }

    public void initViews(){
        cardAddPatient = findViewById(R.id.cardAddPatient);
        cardAddDoctor = findViewById(R.id.cardAddDoctor);
        cardScheduleAppointment = findViewById(R.id.cardScheduleAppointment);
        cardViewUsers = findViewById(R.id.cardViewUsers);
        cardHospitalsMap = findViewById(R.id.cardHospitalsMap);
    }

    public void configurarIntents(){
        cardAddPatient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, PatientOptionsActivity.class);
                startActivity(intent);
            }
        });

        cardAddDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, DoctorOptionsActivity.class);
                startActivity(intent);
            }
        });

        cardScheduleAppointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, AppointmentOptionsActivity.class);
                startActivity(intent);
            }
        });

        cardViewUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, ListUsuariosActivity.class);
                startActivity(intent);
            }
        });

        cardHospitalsMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, HospitalsMapActivity.class);
                startActivity(intent);
            }
        });
    }
}