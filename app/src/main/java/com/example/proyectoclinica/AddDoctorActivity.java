package com.example.proyectoclinica;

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
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import static android.content.Context.SENSOR_SERVICE; // Para acceder al SENSOR_SERVICE

public class AddDoctorActivity extends AppCompatActivity implements SensorEventListener {

    Toolbar toolbar;
    TextInputLayout tilDoctorFirstName, tilDoctorLastName, tilDoctorSpecialty;
    TextInputLayout tilDoctorLicense, tilDoctorPhone, tilDoctorEmail;

    TextInputEditText etDoctorFirstName, etDoctorLastName, etDoctorLicense;
    TextInputEditText etDoctorPhone, etDoctorEmail;

    AutoCompleteTextView actvDoctorSpecialty;

    MaterialButton btnSaveDoctor, btnCancelDoctor;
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
        setContentView(R.layout.activity_add_doctor);

        initViews();
        configurarToolbar();
        configurarDropdownEspecialidad();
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
        etDoctorFirstName.setText("");
        etDoctorLastName.setText("");
        actvDoctorSpecialty.setText("", false); // 'false' para no mostrar el dropdown
        etDoctorLicense.setText("");
        etDoctorPhone.setText("");
        etDoctorEmail.setText("");

        // Opcional: limpiar errores
        tilDoctorFirstName.setError(null);
        tilDoctorLastName.setError(null);
        tilDoctorSpecialty.setError(null);
        tilDoctorLicense.setError(null);
        tilDoctorPhone.setError(null);
        tilDoctorEmail.setError(null);

        Toast.makeText(this, "Formulario de Doctor limpiado por sacudida", Toast.LENGTH_LONG).show();
        etDoctorFirstName.requestFocus(); // Enfocar el primer campo
    }

    public void initViews() {
        // TextInputLayouts
        tilDoctorFirstName = findViewById(R.id.tilDoctorFirstName);
        tilDoctorLastName = findViewById(R.id.tilDoctorLastName);
        tilDoctorSpecialty = findViewById(R.id.tilDoctorSpecialty);
        tilDoctorLicense = findViewById(R.id.tilDoctorLicense);
        tilDoctorPhone = findViewById(R.id.tilDoctorPhone);
        tilDoctorEmail = findViewById(R.id.tilDoctorEmail);

        // TextInputEditTexts
        etDoctorFirstName = findViewById(R.id.etDoctorFirstName);
        etDoctorLastName = findViewById(R.id.etDoctorLastName);
        etDoctorLicense = findViewById(R.id.etDoctorLicense);
        etDoctorPhone = findViewById(R.id.etDoctorPhone);
        etDoctorEmail = findViewById(R.id.etDoctorEmail);

        // AutoCompleteTextView
        actvDoctorSpecialty = findViewById(R.id.actvDoctorSpecialty);

        // Botones
        btnSaveDoctor = findViewById(R.id.btnSaveDoctor);
        btnCancelDoctor = findViewById(R.id.btnCancelDoctor);

        // Toolbar
        toolbar = findViewById(R.id.toolbar);

        //Switch
        shakeToClearSwitch = findViewById(R.id.shake_to_clear_switch);
    }

    private void configurarSensor() {
        shakeToClearSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            isSensorEnabled = isChecked;
            if (isChecked) {
                sensorManager.registerListener(AddDoctorActivity.this, accelerometer, SensorManager.SENSOR_DELAY_UI);
                Toast.makeText(this, "Sensor activado", Toast.LENGTH_SHORT).show();
            } else {
                sensorManager.unregisterListener(AddDoctorActivity.this);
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

    private void configurarDropdownEspecialidad() {
        String[] specialtyOptions = getResources().getStringArray(R.array.specialty_options); // Asegúrate de tener este array en strings.xml
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                specialtyOptions
        );
        actvDoctorSpecialty.setAdapter(adapter);
    }

    public void configurarIntents() {
        btnSaveDoctor.setOnClickListener(v -> {
            if (validarCampos()) {
                guardarDoctor();
            }
        });

        btnCancelDoctor.setOnClickListener(v -> finish());
    }

    public boolean validarCampos() {
        boolean esValido = true;

        String nombre = etDoctorFirstName.getText().toString().trim();
        if (nombre.isEmpty()) {
            tilDoctorFirstName.setError("El nombre es requerido");
            etDoctorFirstName.requestFocus();
            esValido = false;
        } else {
            tilDoctorFirstName.setError(null);
        }

        String apellido = etDoctorLastName.getText().toString().trim();
        if (apellido.isEmpty()) {
            tilDoctorLastName.setError("El apellido es requerido");
            if (esValido) etDoctorLastName.requestFocus();
            esValido = false;
        } else {
            tilDoctorLastName.setError(null);
        }

        String especialidad = actvDoctorSpecialty.getText().toString().trim();
        if (especialidad.isEmpty()) {
            tilDoctorSpecialty.setError("La especialidad es requerida");
            if (esValido) actvDoctorSpecialty.requestFocus();
            esValido = false;
        } else {
            tilDoctorSpecialty.setError(null);
        }

        String matricula = etDoctorLicense.getText().toString().trim();
        if (matricula.isEmpty()) {
            tilDoctorLicense.setError("La matrícula es requerida");
            if (esValido) etDoctorLicense.requestFocus();
            esValido = false;
        } else {
            tilDoctorLicense.setError(null);
        }

        String telefono = etDoctorPhone.getText().toString().trim();
        if (telefono.isEmpty()) {
            tilDoctorPhone.setError("El teléfono es requerido");
            if (esValido) etDoctorPhone.requestFocus();
            esValido = false;
        } else {
            tilDoctorPhone.setError(null);
        }

        String email = etDoctorEmail.getText().toString().trim();
        if (email.isEmpty()) {
            tilDoctorEmail.setError("El correo es requerido");
            if (esValido) etDoctorEmail.requestFocus();
            esValido = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilDoctorEmail.setError("El correo no es válido");
            if (esValido) etDoctorEmail.requestFocus();
            esValido = false;
        } else {
            tilDoctorEmail.setError(null);
        }

        return esValido;
    }

    private void guardarDoctor() {
        String nombre = etDoctorFirstName.getText().toString().trim();
        String apellido = etDoctorLastName.getText().toString().trim();
        String especialidad = actvDoctorSpecialty.getText().toString().trim();
        String matricula = etDoctorLicense.getText().toString().trim();
        String telefono = etDoctorPhone.getText().toString().trim();
        String email = etDoctorEmail.getText().toString().trim();

        DBHelper dbDoctor = new DBHelper(this);
        boolean resultado = dbDoctor.insertarDoctor(nombre, apellido, especialidad,
                matricula, telefono, email);

        if (resultado) {
            Toast.makeText(this, "Doctor guardado exitosamente", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error al guardar doctor", Toast.LENGTH_SHORT).show();
        }
    }
}
