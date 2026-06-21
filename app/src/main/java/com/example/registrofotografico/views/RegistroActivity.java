package com.example.registrofotografico.views;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.registrofotografico.R;
import android.util.Base64;

import java.io.ByteArrayOutputStream;

import com.example.registrofotografico.dao.PersonaDAO;
import com.example.registrofotografico.models.Persona;
import android.graphics.BitmapFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class RegistroActivity extends AppCompatActivity {

    private static final int REQUEST_IMAGE_CAPTURE = 1;

    private EditText txtNombre;
    private EditText txtCorreo;

    private ImageView imgFoto;

    private Button btnCapturar;
    private Button btnGuardar;
    private Button btnVerRegistros;

    private Bitmap bitmapFoto;
    private int idPersona = 0;

    private PersonaDAO personaDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        txtNombre = findViewById(R.id.txtNombre);
        txtCorreo = findViewById(R.id.txtCorreo);

        imgFoto = findViewById(R.id.imgFoto);

        btnCapturar = findViewById(R.id.btnCapturar);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVerRegistros = findViewById(R.id.btnVerRegistros);
        personaDAO = new PersonaDAO(this);

        if (getIntent().hasExtra("id")) {

            idPersona = getIntent().getIntExtra("id", -1);

            cargarPersona();

        }

        // Capturar fotografía
        btnCapturar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {

                    Intent intent =
                            new Intent(
                                    MediaStore.ACTION_IMAGE_CAPTURE
                            );

                    startActivityForResult(
                            intent,
                            REQUEST_IMAGE_CAPTURE
                    );

                } catch (Exception e) {

                    Toast.makeText(
                            RegistroActivity.this,
                            "Error al abrir la cámara",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });

        // Abrir listado
        btnVerRegistros.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent =
                        new Intent(
                                RegistroActivity.this,
                                ListaPersonasActivity.class
                        );

                startActivity(intent);
            }
        });

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                guardarRegistro();

            }
        });
    }

    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {
        super.onActivityResult(
                requestCode,
                resultCode,
                data
        );

        if (requestCode == REQUEST_IMAGE_CAPTURE
                && resultCode == RESULT_OK
                && data != null) {

            Bundle extras = data.getExtras();

            if (extras != null) {

                bitmapFoto =
                        (Bitmap) extras.get("data");

                imgFoto.setImageBitmap(bitmapFoto);
            }
        }
    }
    private void guardarRegistro() {

        String nombre =
                txtNombre.getText().toString().trim();

        String correo =
                txtCorreo.getText().toString().trim();

        if (nombre.isEmpty()) {

            Toast.makeText(
                    this,
                    "Ingrese el nombre",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (correo.isEmpty()) {

            Toast.makeText(
                    this,
                    "Ingrese el correo",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (bitmapFoto == null) {

            Toast.makeText(
                    this,
                    "Capture una fotografía",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        String fotoBase64 =
                convertirImagenBase64(bitmapFoto);

        String fechaRegistro =
                new SimpleDateFormat(
                        "yyyy-MM-dd HH:mm:ss",
                        Locale.getDefault()
                ).format(new Date());

        Persona persona =
                new Persona();

        persona.setNombre(nombre);
        persona.setCorreo(correo);
        persona.setFotoBase64(fotoBase64);
        persona.setFechaRegistro(fechaRegistro);

        long resultado;

        if (idPersona == 0) {

            resultado = personaDAO.insertarPersona(persona);

        } else {

            persona.setId(idPersona);

            resultado = personaDAO.actualizarPersona(persona);

        }

        if (resultado > 0) {

            Toast.makeText(
                    this,
                    idPersona == 0
                            ? "Registro guardado correctamente"
                            : "Registro actualizado correctamente",
                    Toast.LENGTH_LONG
            ).show();

            txtNombre.setText("");
            txtCorreo.setText("");

            imgFoto.setImageDrawable(null);

            bitmapFoto = null;

            idPersona = 0;


        } else {

            Toast.makeText(
                    this,
                    "Error al guardar",
                    Toast.LENGTH_LONG
            ).show();
        }
    }
    private String convertirImagenBase64(Bitmap bitmap) {

        ByteArrayOutputStream baos =
                new ByteArrayOutputStream();

        bitmap.compress(
                Bitmap.CompressFormat.JPEG,
                80,
                baos
        );

        byte[] imagenBytes =
                baos.toByteArray();

        return Base64.encodeToString(
                imagenBytes,
                Base64.DEFAULT
        );
    }
    private void cargarPersona() {

        Persona persona =
                personaDAO.obtenerPersonaPorId(idPersona);

        if (persona == null) {
            return;
        }

        // Mantener el ID del registro que se está editando
        idPersona = persona.getId();

        txtNombre.setText(persona.getNombre());

        txtCorreo.setText(persona.getCorreo());

        byte[] bytes = Base64.decode(
                persona.getFotoBase64(),
                Base64.DEFAULT
        );

        bitmapFoto = BitmapFactory.decodeByteArray(
                bytes,
                0,
                bytes.length
        );

        imgFoto.setImageBitmap(bitmapFoto);

    }
}