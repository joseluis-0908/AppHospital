package com.example.actividadhsjdp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Entorno_Adulto extends AppCompatActivity {
    Button ANTERIOR;
    Button Jugar_adulto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entorno__adulto);

        //Pasar a la siguente activity de entrono adulto a Juego actividades//

        Jugar_adulto=(Button)findViewById(R.id.Ju_adulto);
        Jugar_adulto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Entorno_Adulto.this,Juego_Actividades.class);
                startActivity(i);
            }
        });


        //Regresar a la activty de Rol_Paciente//
       ANTERIOR=(Button)findViewById(R.id.andul);
       ANTERIOR.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {onBackPressed();

           }
       });


    }
}