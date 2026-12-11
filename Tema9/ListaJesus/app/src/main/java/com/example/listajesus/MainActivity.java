package com.example.listajesus;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String URL_LISTAR = "http://10.0.2.2/api/listar.php";

    private final List<Videojuego> lista = new ArrayList<>();
    private AdaptadorVideojuego adaptador;
    private RequestQueue cola;
    private CircularProgressIndicator progreso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rvLista = findViewById(R.id.rvLista);
        rvLista.setLayoutManager(new LinearLayoutManager(this));
        adaptador = new AdaptadorVideojuego(lista);
        rvLista.setAdapter(adaptador);

        progreso = findViewById(R.id.progreso);
        cola = Volley.newRequestQueue(this);
        cargarDatos();
    }

    // Pide la lista a listar.php
    private void cargarDatos() {
        progreso.setVisibility(View.VISIBLE);
        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET, URL_LISTAR, null,
                respuesta -> {
                    progreso.setVisibility(View.GONE);
                    rellenarLista(respuesta);
                },
                error -> {
                    progreso.setVisibility(View.GONE);
                    Log.e("MainActivity", "Error al pedir la lista: " + error.toString());
                    Toast.makeText(this, "No se ha podido conectar con el servidor", Toast.LENGTH_LONG).show();
                });
        cola.add(peticion);
    }

    // Llena la lista recorriendo el JSONArray de la respuesta
    private void rellenarLista(JSONArray array) {
        lista.clear();
        try {
            for (int i = 0; i < array.length(); i++) {
                JSONObject objeto = array.getJSONObject(i);
                lista.add(new Videojuego(
                        objeto.getInt("id"),
                        objeto.getString("titulo"),
                        objeto.getString("anio"),
                        objeto.getString("imagen")));
            }
        } catch (JSONException e) {
            Log.e("MainActivity", "JSON mal formado", e);
            Toast.makeText(this, "La respuesta del servidor no es válida", Toast.LENGTH_LONG).show();
        }
        adaptador.notifyDataSetChanged();
    }
}