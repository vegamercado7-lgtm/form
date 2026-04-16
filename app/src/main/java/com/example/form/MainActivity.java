package com.example.form;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static String dataUserCache="dataUser";
    private static final int modo_private = Context.MODE_PRIVATE;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    AppCompatButton btnGuardar;
    EditText edtNombre;
    EditText edtEdad;
    Spinner spinFrutas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        btnGuardar = findViewById(R.id.btnGuardar);
        edtNombre = findViewById(R.id.edtNombre);
        edtEdad = findViewById(R.id.edtEdad);
        spinFrutas = findViewById(R.id.spinFrutas);

        sharedPreferences = getSharedPreferences(dataUserCache, modo_private);
        editor = sharedPreferences.edit();

        validarGuardar();

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.frutas,
                android.R.layout.simple_spinner_item
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinFrutas.setAdapter(adapter);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre = edtNombre.getText().toString();
                String edad = edtEdad.getText().toString();
                String fruta = spinFrutas.getSelectedItem().toString();

                if (nombre.isEmpty() || edad.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Los campos estan vacios", Toast.LENGTH_LONG).show();
                } else if (spinFrutas.getSelectedItemPosition() == 0) {
                    Toast.makeText(MainActivity.this, "Seleccione una fruta", Toast.LENGTH_SHORT).show();
                } else {

                    editor.putString("nombre", nombre);
                    editor.putString("edad", edad);
                    editor.putString("fruta", fruta);
                    editor.commit(); // dejo commit porque tú lo usas

                    Intent i = new Intent(MainActivity.this, segundaPantalla.class);
                    startActivity(i);
                    finish();
                }
            }
        });
    }
    private void validarGuardar() {

        String user = this.getSharedPreferences(dataUserCache, modo_private)
                .getString("nombre","0");

        if (!user.equalsIgnoreCase("0")){
            Intent i = new Intent(MainActivity.this, segundaPantalla.class);
            startActivity(i);
            finish();
        }
    }
}