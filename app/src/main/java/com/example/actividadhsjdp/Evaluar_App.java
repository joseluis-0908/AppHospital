package com.example.actividadhsjdp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Evaluar_App extends AppCompatActivity {
    Button Terminar;
    private EditText Nombre_Apellido, Edad;
    private RadioButton Buena, Mala, Excelente;
    Button Registrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluar__app);



        //Inicializamos las variables//
        Nombre_Apellido = (EditText) findViewById(R.id.nom_apell);
        Edad = (EditText) findViewById(R.id.edsatis);
        Buena = (RadioButton) findViewById(R.id.Buena);
        Mala = (RadioButton) findViewById(R.id.mala);
        Excelente = (RadioButton) findViewById(R.id.Excelente);
       Registrar = (Button) findViewById(R.id.Registro);

       //Ingresar a la siguente actividad de Registro_Persona//
       Registrar.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               Intent i=new Intent(Evaluar_App.this,Registro_Persona.class);

               //pase el dato con putExtra a la otra activity
               i.putExtra("Nombre",Nombre_Apellido.getText().toString());
               startActivity(i);
           }
       });

                //INGRESAR ATRAS//
        Terminar = (Button) findViewById(R.id.Terminar);
        Terminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {onBackPressed(); }
        });
       }
         public void Registro(View v){
        String nom_apell=Nombre_Apellido.getText().toString();
        String edsatis=Edad.getText().toString();

        if(nom_apell.length()==0){
            Toast.makeText(this, "Debes Ingresar Nombre y Apellido",Toast.LENGTH_LONG).show();
        }
        if(edsatis.length()==0){
            Toast.makeText(this,"Debes Ingresar la edad",Toast.LENGTH_LONG).show();
        }
        if(nom_apell.length() != 0 && edsatis.length() !=0){
            Toast.makeText(this,"Registro en Proceso .... ",Toast.LENGTH_LONG).show();
        }

         }
    }








