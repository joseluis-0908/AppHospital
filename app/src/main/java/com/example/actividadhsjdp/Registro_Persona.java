package com.example.actividadhsjdp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Registro_Persona extends AppCompatActivity {
    Button salir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro__persona);
        salir=(Button)findViewById(R.id.FIN);
        salir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {onBackPressed(); }
        });

        TextView Reciregistro=(TextView)findViewById(R.id.FinalR);
        Intent i=getIntent();
        Reciregistro.setText(i.getStringExtra("Nombre"));

    }
}