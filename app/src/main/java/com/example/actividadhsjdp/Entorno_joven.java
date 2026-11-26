package com.example.actividadhsjdp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Entorno_joven extends AppCompatActivity {
    Button ANTERIOR;
    Button Jugar_ahora;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entorno_joven);

        //Pasar a la siguiente activity a juego_actuvidades//

        Jugar_ahora=(Button)findViewById(R.id.ju_ah);
        Jugar_ahora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Entorno_joven.this,Juego_Actividades.class);
                startActivity(i);
            }
        });


        //REGRESAR ACTIVITY A ROL PACIENTE //
        ANTERIOR=(Button)findViewById(R.id.antjov);
        ANTERIOR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {onBackPressed();

            }
        });

    }
}