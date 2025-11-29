package com.example.proyectoclinica;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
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
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import static android.content.Context.SENSOR_SERVICE; // Para acceder al SENSOR_SERVICE

public class AddAppointmentActivity extends AppCompatActivity implements SensorEventListener{

    TextInputLayout tilAppointmentPatient, tilAppointmentDoctor, tilAppointmentDate;
    TextInputLayout tilAppointmentTime, tilAppointmentReason;

    AutoCompleteTextView actvAppointmentPatient, actvAppointmentDoctor;
    TextInputEditText etAppointmentDate, etAppointmentTime, etAppointmentReason;

    MaterialButton btnSaveAppointment, btnCancelAppointment;
    Toolbar toolbar;

    DBHelper dbHelper;
    HashMap<String, Integer> mapaPacientes; // Mapea "Nombre Apellido" -> ID
    HashMap<String, Integer> mapaDoctores;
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
        setContentView(R.layout.activity_add_appointment);

        initViews();
        configurarToolbar();
        cargarDatosDropdowns();
        configurarDatePicker();
        configurarTimePicker();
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
        // Para AutoCompleteTextViews, es mejor usar `setText("", false)`
        actvAppointmentPatient.setText("", false);
        actvAppointmentDoctor.setText("", false);
        etAppointmentDate.setText("");
        etAppointmentTime.setText("");
        etAppointmentReason.setText("");

        // Opcional: limpiar errores
        tilAppointmentPatient.setError(null);
        tilAppointmentDoctor.setError(null);
        tilAppointmentDate.setError(null);
        tilAppointmentTime.setError(null);
        tilAppointmentReason.setError(null);

        Toast.makeText(this, "Formulario de Cita limpiado por sacudida", Toast.LENGTH_LONG).show();
        actvAppointmentPatient.requestFocus();
    }


    public void initViews() {
        tilAppointmentPatient = findViewById(R.id.tilAppointmentPatient);
        tilAppointmentDoctor = findViewById(R.id.tilAppointmentDoctor);
        tilAppointmentDate = findViewById(R.id.tilAppointmentDate);
        tilAppointmentTime = findViewById(R.id.tilAppointmentTime);
        tilAppointmentReason = findViewById(R.id.tilAppointmentReason);

        actvAppointmentPatient = findViewById(R.id.actvAppointmentPatient);
        actvAppointmentDoctor = findViewById(R.id.actvAppointmentDoctor);

        etAppointmentDate = findViewById(R.id.etAppointmentDate);
        etAppointmentTime = findViewById(R.id.etAppointmentTime);
        etAppointmentReason = findViewById(R.id.etAppointmentReason);

        btnSaveAppointment = findViewById(R.id.btnSaveAppointment);
        btnCancelAppointment = findViewById(R.id.btnCancelAppointment);

        toolbar = findViewById(R.id.toolbar);

        dbHelper = new DBHelper(this);
        mapaPacientes = new HashMap<>();
        mapaDoctores = new HashMap<>();

        shakeToClearSwitch = findViewById(R.id.shake_to_clear_switch);
    }

    private void configurarSensor() {
        shakeToClearSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            isSensorEnabled = isChecked;
            if (isChecked) {
                sensorManager.registerListener(AddAppointmentActivity.this, accelerometer, SensorManager.SENSOR_DELAY_UI);
                Toast.makeText(this, "Sensor activado", Toast.LENGTH_SHORT).show();
            } else {
                sensorManager.unregisterListener(AddAppointmentActivity.this);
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

    private void cargarDatosDropdowns() {
        // Cargar pacientes
        List<Paciente> pacientes = dbHelper.obtenerPacientesParaDropdown();
        List<String> nombresPacientes = new ArrayList<>();

        for (Paciente p : pacientes) {
            String nombreCompleto = p.getNombre() + " " + p.getApellido();
            nombresPacientes.add(nombreCompleto);
            mapaPacientes.put(nombreCompleto, p.getId());
        }

        ArrayAdapter<String> adapterPacientes = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                nombresPacientes
        );
        actvAppointmentPatient.setAdapter(adapterPacientes);

        // Cargar doctores
        List<Doctor> doctores = dbHelper.obtenerDoctoresParaDropdown();
        List<String> nombresDoctores = new ArrayList<>();

        for (Doctor d : doctores) {
            String nombreCompleto = "Dr. " + d.getNombre() + " " + d.getApellido() +
                    " (" + d.getEspecialidad() + ")";
            nombresDoctores.add(nombreCompleto);
            mapaDoctores.put(nombreCompleto, d.getId());
        }

        ArrayAdapter<String> adapterDoctores = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                nombresDoctores
        );
        actvAppointmentDoctor.setAdapter(adapterDoctores);
    }

    private void configurarDatePicker() {
        etAppointmentDate.setOnClickListener(v -> mostrarDatePicker());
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
                    etAppointmentDate.setText(fechaSeleccionada);
                },
                año, mes, dia
        );

        // Fecha mínima: hoy
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private void configurarTimePicker() {
        etAppointmentTime.setOnClickListener(v -> mostrarTimePicker());
    }

    private void mostrarTimePicker() {
        final Calendar calendario = Calendar.getInstance();
        int hora = calendario.get(Calendar.HOUR_OF_DAY);
        int minuto = calendario.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    String horaSeleccionada = String.format("%02d:%02d", hourOfDay, minute);
                    etAppointmentTime.setText(horaSeleccionada);
                },
                hora, minuto, true
        );

        timePickerDialog.show();
    }

    public void configurarIntents() {
        btnSaveAppointment.setOnClickListener(v -> {
            if (validarCampos()) {
                guardarCita();
            }
        });

        btnCancelAppointment.setOnClickListener(v -> finish());
    }

    public boolean validarCampos() {
        boolean esValido = true;

        String paciente = actvAppointmentPatient.getText().toString().trim();
        if (paciente.isEmpty()) {
            tilAppointmentPatient.setError("Debe seleccionar un paciente");
            actvAppointmentPatient.requestFocus();
            esValido = false;
        } else {
            tilAppointmentPatient.setError(null);
        }

        String doctor = actvAppointmentDoctor.getText().toString().trim();
        if (doctor.isEmpty()) {
            tilAppointmentDoctor.setError("Debe seleccionar un doctor");
            if (esValido) actvAppointmentDoctor.requestFocus();
            esValido = false;
        } else {
            tilAppointmentDoctor.setError(null);
        }

        String fecha = etAppointmentDate.getText().toString().trim();
        if (fecha.isEmpty()) {
            tilAppointmentDate.setError("La fecha es requerida");
            if (esValido) etAppointmentDate.requestFocus();
            esValido = false;
        } else {
            tilAppointmentDate.setError(null);
        }

        String hora = etAppointmentTime.getText().toString().trim();
        if (hora.isEmpty()) {
            tilAppointmentTime.setError("La hora es requerida");
            if (esValido) etAppointmentTime.requestFocus();
            esValido = false;
        } else {
            tilAppointmentTime.setError(null);
        }

        String motivo = etAppointmentReason.getText().toString().trim();
        if (motivo.isEmpty()) {
            tilAppointmentReason.setError("El motivo de consulta es requerido");
            if (esValido) etAppointmentReason.requestFocus();
            esValido = false;
        } else {
            tilAppointmentReason.setError(null);
        }

        return esValido;
    }

    private void guardarCita() {
        String nombrePaciente = actvAppointmentPatient.getText().toString().trim();
        String nombreDoctor = actvAppointmentDoctor.getText().toString().trim();
        String fecha = etAppointmentDate.getText().toString().trim();
        String hora = etAppointmentTime.getText().toString().trim();
        String motivo = etAppointmentReason.getText().toString().trim();

        // Obtener IDs desde los mapas
        Integer idPaciente = mapaPacientes.get(nombrePaciente);
        Integer idDoctor = mapaDoctores.get(nombreDoctor);

        if (idPaciente == null || idDoctor == null) {
            Toast.makeText(this, "Error: Seleccione paciente y doctor de la lista", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean resultado = dbHelper.insertarCita(idPaciente, idDoctor, fecha, hora, motivo);

        if (resultado) {
            Toast.makeText(this, "Cita agendada exitosamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al agendar cita", Toast.LENGTH_SHORT).show();
        }
    }
}