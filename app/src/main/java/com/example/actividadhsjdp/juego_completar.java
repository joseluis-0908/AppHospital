package com.example.actividadhsjdp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import java.io.File;
import java.io.IOException;

public class juego_completar extends AppCompatActivity {
Button Enviar;
ImageButton ante;
Button tomar;
ImageView camara;
String rutaImagen;
Button CONTINUAR;

private Button Empieza;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_completar);
        //ingresar a la otra activity de rol_paciente//
        CONTINUAR=(Button)findViewById(R.id.conti);
        CONTINUAR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(juego_completar.this,Rol_paciente.class);
                startActivity(i);
            }
        });

        //Programar la camara//
        tomar = findViewById(R.id.butncamara);
        camara = findViewById(R.id.camer);
        tomar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrircamara();
            }
            private void abrircamara(){
                Intent intent=new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
               //if (intent.resolveActivity(getPackageManager()) !=null){
                   File imagenArchivo=null;
                   try{
                       imagenArchivo=crearImagen();
                   }catch (IOException ex){
                       Log.e("Error", ex.toString());
                   }
                   if (imagenArchivo !=null){

                       Uri fotoUri = FileProvider.getUriForFile(getApplicationContext(),"com.example.actividadhsjdp.fileprovider",imagenArchivo);
                       //this,"com.example.actividadhsjdp.fileprovider",imagenArchivo);
                       intent.putExtra(MediaStore.EXTRA_OUTPUT, fotoUri);
                       startActivityForResult(intent, 1);
                   }
             //  }
            }
        });
          //recibir dato de activiy Datos_personales
        TextView Recibir=(TextView)findViewById(R.id.Recibir);
        Intent i=getIntent();
        Recibir.setText(i.getStringExtra("Nombre"));

        //recgresar a la activity
        ante=(ImageButton)findViewById(R.id.Ant);
        ante.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
             }
        });
    }
    protected void onActivityResult(int requesCode,int resulCode, Intent data) {
        juego_completar.super.onActivityResult(requesCode, resulCode, data);
        if (requesCode == 1 && resulCode == RESULT_OK) {
            Bundle extras = data.getExtras();
            Bitmap imgBitmap = BitmapFactory.decodeFile(rutaImagen);
            camara.setImageBitmap(imgBitmap);
        }
    }
    private File crearImagen() throws IOException {
        String nombreImagen = "foto_";
        File directorio = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File imagen = File.createTempFile(nombreImagen, ".jpg", directorio);

        rutaImagen=imagen.getAbsolutePath();
        return imagen;
    }
   }
