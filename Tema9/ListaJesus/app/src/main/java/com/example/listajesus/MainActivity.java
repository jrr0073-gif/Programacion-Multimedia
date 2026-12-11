package com.example.listajesus;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String URL_LISTAR =
            "http://10.0.2.2/api/listar.php";

    private final List<Videojuego> lista = new ArrayList<>();

    private AdaptadorVideojuego adaptador;
    private RequestQueue cola;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rvLista = findViewById(R.id.rvLista);

        rvLista.setLayoutManager(new LinearLayoutManager(this));

        adaptador = new AdaptadorVideojuego(lista);
        rvLista.setAdapter(adaptador);

        cola = Volley.newRequestQueue(getApplicationContext());

        cargarDatos();
    }

    private void cargarDatos() {

        Log.d("VIDEOJUEGOS", "Conectando a: " + URL_LISTAR);

        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET,
                URL_LISTAR,
                null,

                respuesta -> {
                    Log.d("VIDEOJUEGOS",
                            "JSON recibido: " + respuesta.toString());

                    rellenarLista(respuesta);

                    Toast.makeText(
                            this,
                            "Videojuegos cargados: " + lista.size(),
                            Toast.LENGTH_LONG
                    ).show();
                },

                error -> {
                    Log.e("VIDEOJUEGOS",
                            "Error de Volley: " + error.toString(), error);

                    Toast.makeText(
                            this,
                            "Error: " + error.getClass().getSimpleName(),
                            Toast.LENGTH_LONG
                    ).show();
                }
        );

        peticion.setShouldCache(false);

        peticion.setRetryPolicy(
                new DefaultRetryPolicy(
                        30000,
                        2,
                        1.0f
                )
        );

        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {

        lista.clear();

        try {
            for (int i = 0; i < array.length(); i++) {

                JSONObject objeto = array.getJSONObject(i);

                lista.add(new Videojuego(
                        objeto.getInt("id"),
                        objeto.getString("titulo"),
                        objeto.getString("anio"),
                        objeto.getString("imagen")
                ));
            }

        } catch (JSONException e) {
            Log.e("VIDEOJUEGOS", "Error leyendo JSON", e);
        }

        adaptador.notifyDataSetChanged();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        if (cola != null) {
            cola.cancelAll(this);
        }
    }
}
