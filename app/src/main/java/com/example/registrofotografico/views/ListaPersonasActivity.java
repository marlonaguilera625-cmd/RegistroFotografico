package com.example.registrofotografico.views;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

import com.example.registrofotografico.R;
import com.example.registrofotografico.adapter.PersonaAdapter;
import com.example.registrofotografico.dao.PersonaDAO;
import com.example.registrofotografico.models.Persona;
import android.content.Intent;
import java.util.List;

public class ListaPersonasActivity extends AppCompatActivity {

    private ListView listaPersonas;
    private EditText txtBuscar;
    private TextView txtTotalRegistros;

    private PersonaDAO personaDAO;

    private List<Persona> lista;

    private PersonaAdapter adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_lista_personas);

        listaPersonas = findViewById(R.id.listaPersonas);

        txtBuscar = findViewById(R.id.txtBuscar);
        txtTotalRegistros = findViewById(R.id.txtTotalRegistros);

        personaDAO = new PersonaDAO(this);


        cargarDatos();

        txtBuscar.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start,
                                          int count,
                                          int after) {

            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start,
                                      int before,
                                      int count) {

                adapter.getFilter().filter(s);

            }

            @Override
            public void afterTextChanged(Editable s) {

            }

        });

        listaPersonas.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent,
                                    android.view.View view,
                                    int position,
                                    long id) {

                Persona persona = lista.get(position);

                Intent intent =
                        new Intent(
                                ListaPersonasActivity.this,
                                RegistroActivity.class
                        );

                intent.putExtra(
                        "id",
                        persona.getId()
                );

                startActivity(intent);

            }

        });
        listaPersonas.setOnItemLongClickListener(
                new AdapterView.OnItemLongClickListener() {

                    @Override
                    public boolean onItemLongClick(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {


                        confirmarEliminar(position);

                        return true;
                    }

        });
    }
    @Override
    protected void onResume() {

        super.onResume();

        cargarDatos();

    }

    private void cargarDatos() {

        lista = personaDAO.obtenerPersonas();

        txtTotalRegistros.setText(
                "Total de registros: " + lista.size()
        );

        if (adapter == null) {

            adapter = new PersonaAdapter(
                    this,
                    lista
            );

            listaPersonas.setAdapter(adapter);

        } else {

            adapter.clear();
            adapter.addAll(lista);
            adapter.notifyDataSetChanged();

        }

    }
    private void confirmarEliminar(int position) {

        new AlertDialog.Builder(this)
                .setTitle("Eliminar registro")
                .setMessage("¿Desea eliminar este registro?")
                .setPositiveButton("Sí", (dialog, which) -> {

                    Persona persona = lista.get(position);

                    int resultado =
                            personaDAO.eliminarPersona(
                                    persona.getId()
                            );

                    if (resultado > 0) {

                        cargarDatos();

                    }

                })
                .setNegativeButton("No", null)
                .show();

    }
}