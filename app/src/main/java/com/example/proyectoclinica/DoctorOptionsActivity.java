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

public class DoctorOptionsActivity extends AppCompatActivity {
    MaterialButton btnViewDoctors,btnAddDoctor;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_doctor_options);

        initViews();
        configuarIntents();

    }

    public void initViews(){
        btnViewDoctors = findViewById(R.id.btnViewDoctors);
        btnAddDoctor = findViewById(R.id.btnAddDoctor);
        toolbar = findViewById(R.id.toolbar);
    }

    public void configuarIntents(){
        btnViewDoctors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DoctorOptionsActivity.this, DoctorsListActivity.class);
                startActivity(intent);
            }
        });

        btnAddDoctor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DoctorOptionsActivity.this, AddDoctorActivity.class);
                startActivity(intent);
            }
        });

        toolbar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DoctorOptionsActivity.this, MenuActivity.class);
                startActivity(intent);
            }
        });
    }
}