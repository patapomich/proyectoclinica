package com.example.proyectoclinica;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ListUsuariosActivity extends AppCompatActivity {

    RecyclerView rvUsuarios;
    LinearLayout layoutEmptyUsuarios;
    UsuarioAdapter adapter;
    DBHelper dbHelper;
    List<Usuario> listaUsuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_usuarios);

        initViews();
        configurarToolbar();
        cargarUsuarios();
    }

    public void initViews() {
        rvUsuarios = findViewById(R.id.rvUsuarios);
        layoutEmptyUsuarios = findViewById(R.id.layoutEmptyUsuarios);

        // Configurar RecyclerView
        rvUsuarios.setLayoutManager(new LinearLayoutManager(this));
        rvUsuarios.setHasFixedSize(true);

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

    public void cargarUsuarios() {
        // Obtener usuarios de la base de datos
        listaUsuarios = dbHelper.obtenerTodosLosUsuarios();

        if (listaUsuarios.isEmpty()) {
            // Mostrar mensaje de lista vacía
            rvUsuarios.setVisibility(View.GONE);
            layoutEmptyUsuarios.setVisibility(View.VISIBLE);
        } else {
            // Mostrar lista
            rvUsuarios.setVisibility(View.VISIBLE);
            layoutEmptyUsuarios.setVisibility(View.GONE);

            // Configurar adaptador
            adapter = new UsuarioAdapter(listaUsuarios, new UsuarioAdapter.OnUsuarioClickListener() {
                @Override
                public void onUsuarioClick(Usuario usuario) {
                    // Click en el item completo
                    mostrarDetalleUsuario(usuario);
                }

                @Override
                public void onUsuarioOptionsClick(Usuario usuario) {
                    // Click en el botón de opciones
                    mostrarOpcionesUsuario(usuario);
                }
            });

            rvUsuarios.setAdapter(adapter);
        }
    }

    private void mostrarDetalleUsuario(Usuario usuario) {
        String mensaje = "Usuario: " + usuario.getNombre() + " " + usuario.getApellido() +
                "\nCorreo: " + usuario.getCorreo();
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
    }

    private void mostrarOpcionesUsuario(Usuario usuario) {
        // Aquí puedes abrir un menú de opciones (editar, eliminar, etc.)
        Toast.makeText(this, "Opciones de: " + usuario.getNombre(), Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Recargar usuarios al volver a la activity
        cargarUsuarios();
    }
}