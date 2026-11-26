package com.example.actividadhsjdp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Rol_paciente extends AppCompatActivity {
    Button Atrás;
    Button Adulto;
    Button Joven;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rol_paciente);

        //INGRESAR A LA ACTIVITY DE PACIENTE JOVEN//
        Joven=(Button)findViewById(R.id.pac_jov);
        Joven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Rol_paciente.this,Entorno_joven.class);
                startActivity(i);
            }
        });

        //INGRESAR  AL OTRA ACTIVITY PACIENTE ADULTO//
        Adulto=(Button)findViewById(R.id.paci_ad);
        Adulto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Rol_paciente.this,Entorno_Adulto.class);
                startActivity(i);
            }
        });


        Atrás=(Button)findViewById(R.id.Atr);
        Atrás.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {onBackPressed();
            }
        });
      }
   }