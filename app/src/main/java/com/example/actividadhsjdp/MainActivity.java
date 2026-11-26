  package com.example.actividadhsjdp;

  import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

  public class MainActivity extends AppCompatActivity {
//ingresar a una activity despues
    Button Ingresa;

    TextView _texto;
    EditText _eNombre;
    Button  _boton;
    ImageView _imagen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toast.makeText(this, "OnCreate", Toast.LENGTH_SHORT).show();
        // La actividad está creada.
        Ingresa=(Button)findViewById(R.id.Inicio);
        Ingresa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent( MainActivity.this,Datos_personales.class);
                startActivity(i);
            }
        });
    }

}