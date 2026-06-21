package com.example.registrofotografico.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Filter;
import android.widget.Filterable;


import com.example.registrofotografico.R;
import com.example.registrofotografico.models.Persona;

import java.util.List;
import java.util.ArrayList;

public class PersonaAdapter extends ArrayAdapter<Persona> implements Filterable {

    private Context context;
    private List<Persona> lista;
    private List<Persona> listaCompleta;

    public PersonaAdapter(
            Context context,
            List<Persona> lista
    ) {
        super(context, 0, lista);

        this.context = context;
        this.lista = lista;
        this.listaCompleta = new ArrayList<>(lista);
    }

    @Override
    public View getView(
            int position,
            View convertView,
            ViewGroup parent
    ) {

        if (convertView == null) {

            convertView =
                    LayoutInflater.from(context)
                            .inflate(
                                    R.layout.item_persona,
                                    parent,
                                    false
                            );
        }

        Persona persona =
                lista.get(position);

        ImageView imgPersona =
                convertView.findViewById(
                        R.id.imgPersona
                );

        TextView txtNombre =
                convertView.findViewById(
                        R.id.txtNombrePersona
                );

        TextView txtCorreo =
                convertView.findViewById(
                        R.id.txtCorreoPersona
                );
        TextView txtFecha =
                convertView.findViewById(
                        R.id.txtFechaPersona
                );

        txtNombre.setText(
                persona.getNombre()
        );

        txtCorreo.setText(
                persona.getCorreo()
        );
        txtFecha.setText(
                "🕒 " + persona.getFechaRegistro()
        );

        try {

            byte[] bytes =
                    Base64.decode(
                            persona.getFotoBase64(),
                            Base64.DEFAULT
                    );

            Bitmap bitmap =
                    BitmapFactory.decodeByteArray(
                            bytes,
                            0,
                            bytes.length
                    );

            imgPersona.setImageBitmap(bitmap);

        } catch (Exception e) {

            imgPersona.setImageResource(
                    android.R.drawable.ic_menu_report_image
            );
        }

        return convertView;
    }
    @Override
    public Filter getFilter() {

        return new Filter() {

            @Override
            protected FilterResults performFiltering(CharSequence constraint) {

                List<Persona> listaFiltrada = new ArrayList<>();

                if (constraint == null || constraint.length() == 0) {

                    listaFiltrada.addAll(listaCompleta);

                } else {

                    String filtro =
                            constraint.toString().toLowerCase().trim();

                    for (Persona persona : listaCompleta) {

                        if (persona.getNombre()
                                .toLowerCase()
                                .contains(filtro)) {

                            listaFiltrada.add(persona);

                        }
                    }
                }

                FilterResults results = new FilterResults();
                results.values = listaFiltrada;

                return results;
            }

            @Override
            protected void publishResults(CharSequence constraint,
                                          FilterResults results) {

                lista.clear();

                lista.addAll((List<Persona>) results.values);

                notifyDataSetChanged();

            }
        };
    }
}