package com.example.actividadhsjdp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;


public class Datos_personales extends AppCompatActivity  {

    Button button;
    Button Ingresa;
    Button Enviar;

//inicializa variables para fecha de nacimiento//
    private EditText txtFechaNacimiento;
     private String FechaNacimiento;

    //regrasar una activity
    ImageButton ant;
    //inicializamos componentes de cada variable pra la interfaz En campos de texto
    private EditText Nombre, Nací, Dirección,Teléfono,Profesión,Edad,txtNom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_datos_personales);
        Toast.makeText(this, "OnCreate", Toast.LENGTH_SHORT).show();

        //programar Fecha de nacimiento con calendario//
        txtFechaNacimiento=findViewById(R.id.txtDi);
        txtFechaNacimiento.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                DatePickerDialog datePickerDialog= new DatePickerDialog(Datos_personales.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int mes, int dia) {
                        Calendar calendarResultado=Calendar.getInstance();
                        calendar.set(Calendar.YEAR,year);
                        calendar.set(calendar.MONTH,mes);
                        calendar.set(calendar.DAY_OF_MONTH,dia);
                        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("dd/MM/YYYY", Locale.getDefault());
                        Date date=calendarResultado.getTime();
                        FechaNacimiento=simpleDateFormat.format(date);
                        txtFechaNacimiento.setText(FechaNacimiento);
                    }
                },calendar.get(Calendar.YEAR)-1,calendar.get(Calendar.MONTH),calendar.get(Calendar.DAY_OF_MONTH));
                datePickerDialog.show();
            }
        });

        //pase el valor siguiente Activity
    EditText txtNom=(EditText)findViewById(R.id.txtNom);

        //CAMBIAR A LA SIGUIENTE ACTIVITY juego_completar CON EL BOTTON ENVIAR
        Enviar=(Button)findViewById(R.id.button);
        Enviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Datos_personales.this,juego_completar.class);

                 //pase el dato con putExtra a la otra activity
            i.putExtra("Nombre",txtNom.getText().toString());
                startActivity(i);
            }
        });

                //regrasar una activity
        ant=(ImageButton) findViewById(R.id.antes);
    ant.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            onBackPressed();
        }
    });
       //asignamos los valores de cada componente de la interfaz de cada variable
    Nombre=(EditText) findViewById(R.id.txtNom);
       Nací=(EditText) findViewById(R.id.txtDi);
       Dirección=(EditText) findViewById(R.id.txtDir);
       Teléfono=(EditText)findViewById(R.id.txtTel);
       Profesión=(EditText)findViewById(R.id.txtPro);
       Edad=(EditText)findViewById(R.id.txtEd);
    }
    //definimos un metodo para ejecutar diferntes campos que se llenen al presionar el boton enviar
    public void Enviar(View v){
        if (Nombre.getText().toString().isEmpty()){
            Toast.makeText(this,"Campo Nombre Vacío",Toast.LENGTH_LONG).show();
        }else{
            if(Nací.getText().toString().isEmpty()){
                Toast.makeText(this,"El campo Nací esta vacío",Toast.LENGTH_LONG).show();
            }else{
                if(Teléfono.getText().toString().isEmpty()){
                    Toast.makeText(this,"El campo Teléfono esta vacío",Toast.LENGTH_LONG).show();
                }else{
                    if(Profesión.getText().toString().isEmpty()){
                        Toast.makeText(this,"El campo Profesión esta vacío",Toast.LENGTH_LONG).show();
                    }else{
                       if(Edad.getText().toString().isEmpty()){
                           Toast.makeText(this,"El campo Edad esta vacío",Toast.LENGTH_LONG).show();
                       } else {
                           Toast.makeText(this,"Gracias Estimado Paciente por tus Datos",Toast.LENGTH_LONG).show();
                       }
                    }
                }
            }
        }
    }

 }