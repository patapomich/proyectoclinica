package com.example.proyectoclinica;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class MenuActivity extends AppCompatActivity {
    MaterialCardView cardAddPatient, cardAddDoctor, cardScheduleAppointment, cardViewUsers, cardHospitalsMap, cardPharmacy;
    ImageButton btnLogout;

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
        cardPharmacy = findViewById(R.id.cardPharmacy);
        btnLogout = findViewById(R.id.btnLogout);
    }

    private void mostrarDialogoDeCierreDeSesion() {
        new AlertDialog.Builder(this)
                .setTitle("Cerrar Sesión")
                .setMessage("¿Estás seguro de que quieres cerrar sesión?")
                .setPositiveButton("Sí", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Redirigir a LoginActivity
                        Intent intent = new Intent(MenuActivity.this, LoginActivity.class);
                        // Limpiar todas las actividades anteriores
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    }
                })
                .setNegativeButton("No", null)
                .show();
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

        cardPharmacy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, ProductListActivity.class);
                startActivity(intent);
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarDialogoDeCierreDeSesion();
            }
        });
    }
}