package com.ucenm.ucenmapp.views;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ucenm.ucenmapp.R;
import com.ucenm.ucenmapp.dao.ClientesDAO;
import com.ucenm.ucenmapp.models.Clientes;

import java.util.ArrayList;

public class ActivityList extends AppCompatActivity {

    ListView listaClientes;
    ClientesDAO clientesDAO;
        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_list);

            listaClientes = findViewById(R.id.listaClientes);

            clientesDAO = new ClientesDAO(this);

            ArrayList<Clientes> clientes = clientesDAO.listarClientes();

            ArrayList<String> datos = new ArrayList<>();

            for (Clientes c : clientes) {
                datos.add(c.getNombre() + " " + c.getApellido());
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    datos
            );

            listaClientes.setAdapter(adapter);
        }
}