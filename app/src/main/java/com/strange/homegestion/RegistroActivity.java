package com.strange.homegestion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.textfield.TextInputLayout;

public class RegistroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro);

        //enlazar xml con java — los campos son TextInputLayout, se obtiene el texto de su EditText hijo
        TextInputLayout tilNuevoUsuario = findViewById(R.id.RNombreUsuario);
        TextInputLayout tilNuevaPassword = findViewById(R.id.RNuevaPass);
        TextInputLayout tilConfirmarPassword = findViewById(R.id.RConfirmarPass);
        Button btnRegistrar = findViewById(R.id.RRegistrar);
        TextView tvYaTengoCuenta = findViewById(R.id.RTengoCuenta);

        //al pulsar registrar
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = tilNuevoUsuario.getEditText() != null ? tilNuevoUsuario.getEditText().getText().toString() : "";
                String password = tilNuevaPassword.getEditText() != null ? tilNuevaPassword.getEditText().getText().toString() : "";
                String confirmar = tilConfirmarPassword.getEditText() != null ? tilConfirmarPassword.getEditText().getText().toString() : "";

                //validad que no este vacios
                if (usuario.isEmpty() || password.isEmpty()||confirmar.isEmpty()){
                    Toast.makeText(RegistroActivity.this, "Ingrese todos los campos", Toast.LENGTH_SHORT).show();
                    return;
                }

                //validar que las contraseñas coincidan
                if (!password.equals(confirmar)) {
                    Toast.makeText(RegistroActivity.this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
                    return;
                }

                //guardar en sharedPreferences
                SharedPreferences prefs = getSharedPreferences("MisPreferencias", MODE_PRIVATE);
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("usuario", usuario);
                editor.putString("password", password);
                editor.apply(); //guardar en segundo plano

                Toast.makeText(RegistroActivity.this, "Usuario registrado exitosamente", Toast.LENGTH_SHORT).show();

                // Volver al login automáticamente
                Intent intent = new Intent(RegistroActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }

            });

        tvYaTengoCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegistroActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}