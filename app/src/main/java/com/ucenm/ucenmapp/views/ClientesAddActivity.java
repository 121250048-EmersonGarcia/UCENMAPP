package com.ucenm.ucenmapp.views;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.ucenm.ucenmapp.R;
import com.ucenm.ucenmapp.models.Clientes;

public class ClientesAddActivity extends AppCompatActivity {

    MaterialButton nombre;
    MaterialButton btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_clientes_add);

        nombre = findViewById(R.id.nombre);
        btnAgregar = findViewById(R.id.btnAgregar);

        btnAgregar.setOnClickListener(v->
        {
            Clientes cliente = new Clientes();
            cliente.setNombre(nombre.getText().toString());



        });

    }
}