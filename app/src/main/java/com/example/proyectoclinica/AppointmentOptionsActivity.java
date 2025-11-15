package com.example.proyectoclinica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class AppointmentOptionsActivity extends AppCompatActivity {
    MaterialButton btnViewAppointments, btnScheduleAppointment;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_appointment_options);

        initViews();
        configurarIntents();

    }

    public void initViews(){
        btnViewAppointments = findViewById(R.id.btnViewAppointments);
        btnScheduleAppointment = findViewById(R.id.btnScheduleAppointment);
        toolbar = findViewById(R.id.toolbar);
    }

    public void configurarIntents(){
        btnViewAppointments.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AppointmentOptionsActivity.this, AppointmentsListActivity.class);
                startActivity(intent);
            }
        });

        btnScheduleAppointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AppointmentOptionsActivity.this, AddAppointmentActivity.class);
                startActivity(intent);
            }
        });

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AppointmentOptionsActivity.this, MenuActivity.class);
                startActivity(intent);
            }
        });
    }
}