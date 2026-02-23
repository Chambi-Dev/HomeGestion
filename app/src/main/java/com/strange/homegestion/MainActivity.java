package com.strange.homegestion;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText etUser = findViewById(R.id.etUser);
        EditText etPass = findViewById(R.id.etPassword);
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
                //leer lo que escrbio el usuario
                String usuarioIngresado = etUser.getText().toString();
                String passwordIngresado = etPass.getText().toString();
                //abrir sharePreferences
                SharedPreferences prefs = getSharedPreferences("MisPreferencias", MODE_PRIVATE);
                //leer el usuario y contraseña guardados
                String usuarioGuardado = prefs.getString("usuario", "");
                String passwordGuardado = prefs.getString("password", "");
                //comparar lo que escribio el usuario con lo guardado
                if (usuarioIngresado.equals(usuarioGuardado)&& passwordIngresado.equals(passwordGuardado)&& !usuarioGuardado.isEmpty()){
                    //si coinciden
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Exito")
                            .setMessage("Incisisaste Sesion Correctamente")
                            .setPositiveButton("Acepar", null)
                            .show();
                }else {
                    //si no coinciden
                    new AlertDialog.Builder(MainActivity.this)
                            .setTitle("Error")
                            .setMessage("Usuario o Contraseña Incorrecta")
                            .setPositiveButton("Acepar", null)
                            .show();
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