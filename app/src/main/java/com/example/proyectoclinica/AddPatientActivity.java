package com.example.proyectoclinica;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Calendar;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import static android.content.Context.SENSOR_SERVICE; // Para acceder al SENSOR_SERVICE

public class AddPatientActivity extends AppCompatActivity implements SensorEventListener {
    Toolbar toolbar;
    TextInputLayout tilPatientFirstName, tilPatientLastName, tilPatientBirthDate;
    TextInputLayout tilPatientCI, tilPatientGender, tilPatientAddress;
    TextInputLayout tilPatientPhone, tilPatientEmail;

    TextInputEditText etPatientFirstName, etPatientLastName, etPatientBirthDate;
    TextInputEditText etPatientCI, etPatientAddress, etPatientPhone, etPatientEmail;

    AutoCompleteTextView actvPatientGender;

    MaterialButton btnSavePatient, btnCancelPatient;
    // Variables para el Sensor de Acelerómetro
    private SensorManager sensorManager;
    private Sensor accelerometer;
    private float mAccel; // aceleración actual
    private float mAccelCurrent; // aceleración actual
    private float mAccelLast; // última aceleración

    // Constante para el umbral de detección de sacudida
    private static final float SHAKE_THRESHOLD = 15f; // Puedes ajustar este valor
    private static final int SHAKE_SLOP_TIME_MS = 500; // Tiempo mínimo entre sacudidas
    private long mShakeTimestamp;

    private boolean isSensorEnabled = false;
    private SwitchCompat shakeToClearSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_patient);

        initViews();
        configurarToolbar();
        configurarDropdownGenero();
        configurarDatePicker();
        configurarIntents();
        configurarSensor();


        // **NUEVO: Inicialización del Acelerómetro**
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }

        mAccel = 0.00f;
        mAccelCurrent = SensorManager.GRAVITY_EARTH;
        mAccelLast = SensorManager.GRAVITY_EARTH;
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (isSensorEnabled) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (isSensorEnabled) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (isSensorEnabled && event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

            mAccelLast = mAccelCurrent;
            mAccelCurrent = (float) Math.sqrt((double) (x*x + y*y + z*z));
            float delta = mAccelCurrent - mAccelLast;
            mAccel = mAccel * 0.9f + delta; // Filtrado de paso alto

            // Lógica de detección de sacudida
            if (mAccel > SHAKE_THRESHOLD) {
                final long now = System.currentTimeMillis();
                // Ignorar sacudidas muy cercanas
                if (mShakeTimestamp + SHAKE_SLOP_TIME_MS > now) {
                    return;
                }
                mShakeTimestamp = now;

                // **ACCIÓN: Limpiar campos**
                limpiarCampos();
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // No se necesita implementación
    }

    public void limpiarCampos() {
        etPatientFirstName.setText("");
        etPatientLastName.setText("");
        etPatientBirthDate.setText("");
        etPatientCI.setText("");
        actvPatientGender.setText("", false);
        etPatientAddress.setText("");
        etPatientPhone.setText("");
        etPatientEmail.setText("");

        // Opcional: limpiar errores
        tilPatientFirstName.setError(null);
        tilPatientLastName.setError(null);
        tilPatientBirthDate.setError(null);
        tilPatientCI.setError(null);
        tilPatientGender.setError(null);
        tilPatientAddress.setError(null);
        tilPatientPhone.setError(null);
        tilPatientEmail.setError(null);

        Toast.makeText(this, "Formulario de Paciente limpiado por sacudida", Toast.LENGTH_LONG).show();
        etPatientFirstName.requestFocus();
    }
    public void initViews() {
        // TextInputLayouts
        tilPatientFirstName = findViewById(R.id.tilPatientFirstName);
        tilPatientLastName = findViewById(R.id.tilPatientLastName);
        tilPatientBirthDate = findViewById(R.id.tilPatientBirthDate);
        tilPatientCI = findViewById(R.id.tilPatientCI);
        tilPatientGender = findViewById(R.id.tilPatientGender);
        tilPatientAddress = findViewById(R.id.tilPatientAddress);
        tilPatientPhone = findViewById(R.id.tilPatientPhone);
        tilPatientEmail = findViewById(R.id.tilPatientEmail);

        // TextInputEditTexts
        etPatientFirstName = findViewById(R.id.etPatientFirstName);
        etPatientLastName = findViewById(R.id.etPatientLastName);
        etPatientBirthDate = findViewById(R.id.etPatientBirthDate);
        etPatientCI = findViewById(R.id.etPatientCI);
        etPatientAddress = findViewById(R.id.etPatientAddress);
        etPatientPhone = findViewById(R.id.etPatientPhone);
        etPatientEmail = findViewById(R.id.etPatientEmail);

        // AutoCompleteTextView
        actvPatientGender = findViewById(R.id.actvPatientGender);

        // Botones
        btnSavePatient = findViewById(R.id.btnSavePatient);
        btnCancelPatient = findViewById(R.id.btnCancelPatient);

        // Toolbar
        toolbar = findViewById(R.id.toolbar);

        //Switch
        shakeToClearSwitch = findViewById(R.id.shake_to_clear_switch);
    }

    private void configurarSensor() {
        shakeToClearSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            isSensorEnabled = isChecked;
            if (isChecked) {
                sensorManager.registerListener(AddPatientActivity.this, accelerometer, SensorManager.SENSOR_DELAY_UI);
                Toast.makeText(this, "Sensor activado", Toast.LENGTH_SHORT).show();
            } else {
                sensorManager.unregisterListener(AddPatientActivity.this);
                Toast.makeText(this, "Sensor desactivado", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void configurarToolbar() {
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void configurarDropdownGenero() {
        String[] genderOptions = getResources().getStringArray(R.array.gender_options);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                genderOptions
        );
        actvPatientGender.setAdapter(adapter);
    }

    private void configurarDatePicker() {
        etPatientBirthDate.setOnClickListener(v -> mostrarDatePicker());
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
                    etPatientBirthDate.setText(fechaSeleccionada);
                },
                año, mes, dia
        );

        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    public void configurarIntents() {
        btnSavePatient.setOnClickListener(v -> {
            if (validarCampos()) {
                guardarPaciente();
            }
        });

        btnCancelPatient.setOnClickListener(v -> finish());
    }

    public boolean validarCampos() {
        boolean esValido = true;

        String nombre = etPatientFirstName.getText().toString().trim();
        if (nombre.isEmpty()) {
            tilPatientFirstName.setError("El nombre es requerido");
            etPatientFirstName.requestFocus();
            esValido = false;
        } else {
            tilPatientFirstName.setError(null);
        }

        String apellido = etPatientLastName.getText().toString().trim();
        if (apellido.isEmpty()) {
            tilPatientLastName.setError("El apellido es requerido");
            if (esValido) etPatientLastName.requestFocus();
            esValido = false;
        } else {
            tilPatientLastName.setError(null);
        }

        String fechaNacimiento = etPatientBirthDate.getText().toString().trim();
        if (fechaNacimiento.isEmpty()) {
            tilPatientBirthDate.setError("La fecha de nacimiento es requerida");
            if (esValido) etPatientBirthDate.requestFocus();
            esValido = false;
        } else {
            tilPatientBirthDate.setError(null);
        }

        String ci = etPatientCI.getText().toString().trim();
        if (ci.isEmpty()) {
            tilPatientCI.setError("El CI es requerido");
            if (esValido) etPatientCI.requestFocus();
            esValido = false;
        } else {
            tilPatientCI.setError(null);
        }

        String genero = actvPatientGender.getText().toString().trim();
        if (genero.isEmpty()) {
            tilPatientGender.setError("Debe seleccionar un género");
            if (esValido) actvPatientGender.requestFocus();
            esValido = false;
        } else {
            tilPatientGender.setError(null);
        }

        String direccion = etPatientAddress.getText().toString().trim();
        if (direccion.isEmpty()) {
            tilPatientAddress.setError("La dirección es requerida");
            if (esValido) etPatientAddress.requestFocus();
            esValido = false;
        } else {
            tilPatientAddress.setError(null);
        }

        String telefono = etPatientPhone.getText().toString().trim();
        if (telefono.isEmpty()) {
            tilPatientPhone.setError("El teléfono es requerido");
            if (esValido) etPatientPhone.requestFocus();
            esValido = false;
        } else {
            tilPatientPhone.setError(null);
        }

        String email = etPatientEmail.getText().toString().trim();
        if (email.isEmpty()) {
            tilPatientEmail.setError("El correo es requerido");
            if (esValido) etPatientEmail.requestFocus();
            esValido = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilPatientEmail.setError("El correo no es válido");
            if (esValido) etPatientEmail.requestFocus();
            esValido = false;
        } else {
            tilPatientEmail.setError(null);
        }

        return esValido;
    }

    private void guardarPaciente() {
        String nombre = etPatientFirstName.getText().toString().trim();
        String apellido = etPatientLastName.getText().toString().trim();
        String fechaNacimiento = etPatientBirthDate.getText().toString().trim();
        String ci = etPatientCI.getText().toString().trim();
        String genero = actvPatientGender.getText().toString().trim();
        String direccion = etPatientAddress.getText().toString().trim();
        String telefono = etPatientPhone.getText().toString().trim();
        String email = etPatientEmail.getText().toString().trim();

        DBHelper dbHelper = new DBHelper(this);
        boolean resultado = dbHelper.insertarPaciente(nombre, apellido, fechaNacimiento,
                ci, genero, direccion, telefono, email);

        if (resultado) {
            Toast.makeText(this, "Paciente guardado exitosamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al guardar paciente", Toast.LENGTH_SHORT).show();
        }
    }
}
