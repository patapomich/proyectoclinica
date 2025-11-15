package com.example.proyectoclinica;

import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.util.ArrayList;

public class HospitalsMapActivity extends AppCompatActivity {

    private MapView mapView;
    private ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Configurar OSMDroid
        Configuration.getInstance().load(this, PreferenceManager.getDefaultSharedPreferences(this));

        setContentView(R.layout.activity_hospitals_map);

        initViews();
        setupMap();
        addHospitalMarkers();
    }

    private void initViews() {
        mapView = findViewById(R.id.mapView);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void setupMap() {
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);
        mapView.setBuiltInZoomControls(true);

        IMapController mapController = mapView.getController();
        mapController.setZoom(13.0);

        // Centrar en Santa Cruz de la Sierra, Bolivia (coordenadas aproximadas del centro)
        GeoPoint startPoint = new GeoPoint(-17.7833, -63.1833);
        mapController.setCenter(startPoint);
    }

    private void addHospitalMarkers() {
        // Lista de hospitales de ejemplo (cambia estas coordenadas por las reales)
        ArrayList<Hospital> hospitales = new ArrayList<>();
        hospitales.add(new Hospital("Hospital Japonés", -17.7667, -63.1678));
        hospitales.add(new Hospital("Instituto Oncológico del Oriente Boliviano", -17.7686, -63.1906));
        hospitales.add(new Hospital("Hospital San Juan de Dios", -17.7818, -63.1818));
        hospitales.add(new Hospital("Clínica Foianini", -17.7850, -63.1831));
        hospitales.add(new Hospital("Hospital de Niños Dr. Mario Ortiz Suárez", -17.7828, -63.1813));

        // Agregar marcadores al mapa
        for (Hospital hospital : hospitales) {
            Marker marker = new Marker(mapView);
            marker.setPosition(new GeoPoint(hospital.getLatitud(), hospital.getLongitud()));
            marker.setTitle(hospital.getNombre());
            marker.setSnippet("Toca para más información");
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);

            // Opcional: personalizar el icono del marcador
            // marker.setIcon(ContextCompat.getDrawable(this, R.drawable.ic_hospital_marker));

            mapView.getOverlays().add(marker);
        }

        mapView.invalidate();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }

    // Clase interna para representar un hospital
    private static class Hospital {
        private String nombre;
        private double latitud;
        private double longitud;

        public Hospital(String nombre, double latitud, double longitud) {
            this.nombre = nombre;
            this.latitud = latitud;
            this.longitud = longitud;
        }

        public String getNombre() {
            return nombre;
        }

        public double getLatitud() {
            return latitud;
        }

        public double getLongitud() {
            return longitud;
        }
    }
}