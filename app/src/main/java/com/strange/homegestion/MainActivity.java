package com.strange.homegestion;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    private int intentos = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        TextInputLayout etUser = findViewById(R.id.User);
        TextInputLayout etPass = findViewById(R.id.Pass);
        Button btnIngresar = findViewById(R.id.Enter);

        TextView tvRegistrarse = findViewById(R.id.Registrarme);

        //al pulsar crear cuenta
        tvRegistrarse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //lleva la actividad
                Intent intent = new Intent(MainActivity.this, RegistroActivity.class);
                startActivity(intent);
            }
        });

        //al pulsar ingresar
        btnIngresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                intentos++;


                etUser.setErrorEnabled(false);
                etPass.setErrorEnabled(false);

                if (intentos >= 5) {
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Demasiados Intentos")
                            .setMessage("Has superado el número máximo de intentos. La aplicación se cerrará.")
                            .setPositiveButton("Aceptar", (dialog, which) -> finish())
                            .show();
                }

                //leer lo que escrbio el usuario
                String usuarioIngresado = etUser.getEditText().getText().toString();
                String passwordIngresado = etPass.getEditText().getText().toString();
                //abrir sharePreferences
                SharedPreferences prefs = getSharedPreferences("MisPreferencias", MODE_PRIVATE);

                //leer el usuario y contraseña guardados
                String usuarioGuardado = prefs.getString("usuario", "");
                String passwordGuardado = prefs.getString("password", "");

                boolean error = false;
                int let = 5 - intentos;

                //si estan vacios mostrar error
                if (usuarioIngresado.isEmpty()) {
                    etUser.setError("El usuario no puede estar vacío");
                    Toast.makeText(MainActivity.this, "intento: "+intentos+" te quedan: "+let, Toast.LENGTH_SHORT).show();
                    error = true;
                }else if (!usuarioIngresado.contains("@")) {
                    etUser.setError("El usuario debe contener '@'");
                    error = true;
                }

                //si no tiene 8 caracteres la contraseña agregar error
                if (passwordIngresado.isEmpty()) {
                    etPass.setError("La contraseña no puede estar vacía");
                    Toast.makeText(MainActivity.this, "intento: "+intentos+" te quedan: "+let, Toast.LENGTH_SHORT).show();
                    error = true;
                }else  if (passwordIngresado.length() < 8) {
                    etPass.setError("La contraseña debe tener al menos 8 caracteres");
                    Toast.makeText(MainActivity.this, "intento: "+intentos+" te quedan: "+let, Toast.LENGTH_SHORT).show();
                    error = true;
                }

                if (error) {
                    return;
                }


                //comparar lo que escribio el usuario con lo guardado
                if (usuarioIngresado.equals(usuarioGuardado)&& passwordIngresado.equals(passwordGuardado)&& !usuarioGuardado.isEmpty()){
                    //si coinciden
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Exito")
                            .setMessage("Incisisaste Sesion Correctamente")
                            .setPositiveButton("Acepar", null)
                            .show();
                    Toast.makeText(MainActivity.this, "intento: "+intentos+" te quedan: "+let, Toast.LENGTH_SHORT).show();
                }else {
                    //si no coinciden
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Error")
                            .setMessage("Usuario o Contraseña Incorrecta")
                            .setPositiveButton("Acepar", null)
                            .show();
                    Toast.makeText(MainActivity.this, "intento: "+intentos+" te quedan: "+let, Toast.LENGTH_SHORT).show();
                }
            }
        });






        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




    }
}