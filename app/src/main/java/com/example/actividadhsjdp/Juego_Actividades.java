package com.example.actividadhsjdp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Juego_Actividades extends AppCompatActivity {

Button salirse;
Button Evaluar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego__actividades);
        //pasar a la siguente actividad//
        Evaluar=(Button)findViewById(R.id.Evaluar);
        Evaluar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(Juego_Actividades.this,Evaluar_App.class);
                startActivity(i);
            }
        });

        //abrir un vinculo en el navegador en android studio en  este caso el link de juegos

        WebView view=(WebView)findViewById(R.id.webView);
        view.getSettings().setJavaScriptEnabled(true);//permisos para que las paginas funcionen bien
        view.getSettings().setBuiltInZoomControls(true);//permiete el zoom si la pagina no es responsive
        view.loadUrl("https://pacientessanj.wixsite.com/actividades");

        //metodo para navegar dentro del vebview sn abrir el navegador
        view.setWebViewClient(new WebViewClient(){
            public boolean shouldOverriceUrlLoading(WebView view, String Url){
                return false;//permite que la pagina refresque en el Webview
            }

        });

        //Metodo salir//
        salirse=(Button)findViewById(R.id.salir);
        salirse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {onBackPressed();

            }
        });




    }
}