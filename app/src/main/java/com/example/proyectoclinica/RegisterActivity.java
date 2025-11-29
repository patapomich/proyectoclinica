package com.example.proyectoclinica;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Calendar;

public class RegisterActivity extends AppCompatActivity {

    // Variables
    TextInputLayout tilFirstName, tilLastName, tilEmail, tilPhone;
    TextInputLayout tilBirthDate, tilPasswordRegister, tilConfirmPassword;

    TextInputEditText etFirstName, etLastName, etEmail, etPhone;
    TextInputEditText etBirthDate, etPasswordRegister, etConfirmPassword;

    MaterialButton btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        initViews();
        configurarDatePicker();
        configurarIntents();
    }

    public void initViews() {
        // Layouts
        tilFirstName = findViewById(R.id.tilFirstName);
        tilLastName = findViewById(R.id.tilLastName);
        tilEmail = findViewById(R.id.tilEmail);
        tilPhone = findViewById(R.id.tilPhone);
        tilBirthDate = findViewById(R.id.tilBirthDate);
        tilPasswordRegister = findViewById(R.id.tilPasswordRegister);
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword);

        // EditTexts
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etBirthDate = findViewById(R.id.etBirthDate);
        etPasswordRegister = findViewById(R.id.etPasswordRegister);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        // Botón
        btnRegister = findViewById(R.id.btnRegister);
    }

    private void configurarDatePicker() {
        etBirthDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarDatePicker();
            }
        });
    }

    private void mostrarDatePicker() {
        final Calendar calendario = Calendar.getInstance();
        int año = calendario.get(Calendar.YEAR);
        int mes = calendario.get(Calendar.MONTH);
        int dia = calendario.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String fechaSeleccionada = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year);
                    etBirthDate.setText(fechaSeleccionada);
                },
                año, mes, dia
        );

        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    public void configurarIntents() {
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validarCampos()) {
                    registrarUsuario();
                }
            }
        });
    }

    public boolean validarCampos() {
        boolean esValido = true;

        String nombre = etFirstName.getText().toString().trim();
        if (nombre.isEmpty()) {
            tilFirstName.setError("El nombre es requerido");
            etFirstName.requestFocus();
            esValido = false;
        } else {
            tilFirstName.setError(null);
        }

        String apellido = etLastName.getText().toString().trim();
        if (apellido.isEmpty()) {
            tilLastName.setError("El apellido es requerido");
            if (esValido) etLastName.requestFocus();
            esValido = false;
        } else {
            tilLastName.setError(null);
        }

        String email = etEmail.getText().toString().trim();
        if (email.isEmpty()) {
            tilEmail.setError("El correo es requerido");
            if (esValido) etEmail.requestFocus();
            esValido = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError("El correo no es válido");
            if (esValido) etEmail.requestFocus();
            esValido = false;
        } else {
            tilEmail.setError(null);
        }

        String telefono = etPhone.getText().toString().trim();
        if (telefono.isEmpty()) {
            tilPhone.setError("El teléfono es requerido");
            if (esValido) etPhone.requestFocus();
            esValido = false;
        } else {
            tilPhone.setError(null);
        }

        String fechaNacimiento = etBirthDate.getText().toString().trim();
        if (fechaNacimiento.isEmpty()) {
            tilBirthDate.setError("La fecha de nacimiento es requerida");
            if (esValido) etBirthDate.requestFocus();
            esValido = false;
        } else {
            tilBirthDate.setError(null);
        }

        String password = etPasswordRegister.getText().toString().trim();
        if (password.isEmpty()) {
            tilPasswordRegister.setError("La contraseña es requerida");
            if (esValido) etPasswordRegister.requestFocus();
            esValido = false;
        } else {
            tilPasswordRegister.setError(null);
        }

        String confirmPassword = etConfirmPassword.getText().toString().trim();
        if (confirmPassword.isEmpty()) {
            tilConfirmPassword.setError("Debe confirmar la contraseña");
            if (esValido) etConfirmPassword.requestFocus();
            esValido = false;
        } else if (!password.equals(confirmPassword)) {
            tilConfirmPassword.setError("Las contraseñas no coinciden");
            if (esValido) etConfirmPassword.requestFocus();
            esValido = false;
        } else {
            tilConfirmPassword.setError(null);
        }

        return esValido;
    }

    private void registrarUsuario() {
        String nombre = etFirstName.getText().toString().trim();
        String apellido = etLastName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String telefono = etPhone.getText().toString().trim();
        String fechaNacimiento = etBirthDate.getText().toString().trim();
        String password = etPasswordRegister.getText().toString().trim();

        DBHelper dbUsuario = new DBHelper(this);
        boolean resultado = dbUsuario.insertarUsuario(nombre, apellido, email, telefono, fechaNacimiento, password);

        if (resultado) {
            Toast.makeText(this, "Usuario registrado exitosamente", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Error al registrar usuario", Toast.LENGTH_SHORT).show();
        }
    }
}