package com.example.listajesus;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;

import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";

    private ImageView ivDetalle;
    private TextView tvTituloDetalle;
    private TextView tvAnioDetalle;
    private TextView tvMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barras = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barras.left, barras.top, barras.right, barras.bottom);
            return insets;
        });

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ivDetalle = findViewById(R.id.ivDetalle);
        tvTituloDetalle = findViewById(R.id.tvTituloDetalle);
        tvAnioDetalle = findViewById(R.id.tvAnioDetalle);
        tvMensaje = findViewById(R.id.tvMensaje);

        // El id llega desde la lista; con él se monta ver.php?id=…
        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        String url = Uri.parse("http://10.0.2.2/api/ver.php").buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        RequestQueue cola = Volley.newRequestQueue(this);
        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,
                respuesta -> mostrarVideojuego(respuesta),
                error -> mostrarError(error));
        cola.add(peticion);
    }

    private void mostrarVideojuego(JSONObject respuesta) {
        try {
            String titulo = respuesta.getString("titulo");
            tvTituloDetalle.setText(titulo);
            tvAnioDetalle.setText(respuesta.getString("anio"));
            getSupportActionBar().setTitle(titulo);
            Glide.with(this)
                    .load(respuesta.getString("imagen"))
                    .placeholder(R.mipmap.ic_launcher)
                    .error(R.mipmap.ic_launcher)
                    .into(ivDetalle);
        } catch (JSONException e) {
            Log.e("DetalleActivity", "JSON mal formado", e);
            Toast.makeText(this, "La respuesta del servidor no es válida", Toast.LENGTH_LONG).show();
        }
    }

    // 404: el videojuego ya no existe. Sin respuesta: no hay servidor.
    private void mostrarError(VolleyError error) {
        Log.e("DetalleActivity", "Error al pedir el detalle: " + error.toString());
        if (error.networkResponse != null && error.networkResponse.statusCode == 404) {
            tvMensaje.setText("Este videojuego ya no está en el servidor");
        } else {
            tvMensaje.setText("No se ha podido conectar con el servidor");
        }
        tvMensaje.setVisibility(View.VISIBLE);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}