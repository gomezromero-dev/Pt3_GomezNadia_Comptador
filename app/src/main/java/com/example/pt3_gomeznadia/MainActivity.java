package com.example.pt3_gomeznadia;

import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Creamos los componentes de la interfaz (UI), porque es lo que nos pide el (1.2. Col·loqueu TextViews amb els diferents cicles de vida pels que passa un Activity.)
    private TextView tvOnCreate, tvOnStart, tvOnRestart, tvOnResume, tvOnPause, tvOnStop, tvOnDestroy;
    private RadioGroup rgIdiomas;

    // Contadores para cada estado del ciclo de vida
    private int contadorCreate = 0, contadorStart = 0, contadorRestart = 0;
    private int contadorResume = 0, contadorPause = 0, contadorStop = 0, contadorDestroy = 0;

    // He creado estas variables para poder hacer la traducción.
    private String textoEjecutado;
    private String textoSingular;
    private String textoPlural;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inicializarVistas();

        // Necesitamos configurar el idioma predeterminado de la aplicación.
        seleccionarIdioma("cat");


        rgIdiomas.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbCat) {
                seleccionarIdioma("cat");
            } else if (checkedId == R.id.rbEsp) {
                seleccionarIdioma("esp");
            } else if (checkedId == R.id.rbEng) {
                seleccionarIdioma("eng");
            }
        });

        // Sumamos el contador de onCreate y refrescamos la pantalla
        contadorCreate++;
        actualizarPantalla();
    }


    private void inicializarVistas() {
        tvOnCreate = findViewById(R.id.tvOnCreate);
        tvOnStart = findViewById(R.id.tvOnStart);
        tvOnRestart = findViewById(R.id.tvOnRestart);
        tvOnResume = findViewById(R.id.tvOnResume);
        tvOnPause = findViewById(R.id.tvOnPause);
        tvOnStop = findViewById(R.id.tvOnStop);
        tvOnDestroy = findViewById(R.id.tvOnDestroy);
        rgIdiomas = findViewById(R.id.rgIdiomes);
    }


    private void seleccionarIdioma(String idioma) {
        switch (idioma) {
            case "cat":
                textoEjecutado = "s’ha executat";
                textoSingular = "cop";
                textoPlural = "cops";
                break;
            case "esp":
                textoEjecutado = "se ha ejecutado";
                textoSingular = "vez";
                textoPlural = "veces";
                break;
            case "eng":
                textoEjecutado = "has been executed";
                textoSingular = "time";
                textoPlural = "times";
                break;
        }
        // Cada vez que cambiamos el idioma, volvemos a renderizar los textos
        actualizarPantalla();
    }


    private String obtenerPalabraVez(int contador) {
        if (contador == 1) {
            return textoSingular;
        } else {
            return textoPlural;
        }
    }


    private void actualizarPantalla() {
        tvOnCreate.setText("onCreate() → " + textoEjecutado + " " + contadorCreate + " " + obtenerPalabraVez(contadorCreate));
        tvOnStart.setText("onStart() → " + textoEjecutado + " " + contadorStart + " " + obtenerPalabraVez(contadorStart));
        tvOnRestart.setText("onRestart() → " + textoEjecutado + " " + contadorRestart + " " + obtenerPalabraVez(contadorRestart));
        tvOnResume.setText("onResume() → " + textoEjecutado + " " + contadorResume + " " + obtenerPalabraVez(contadorResume));
        tvOnPause.setText("onPause() → " + textoEjecutado + " " + contadorPause + " " + obtenerPalabraVez(contadorPause));
        tvOnStop.setText("onStop() → " + textoEjecutado + " " + contadorStop + " " + obtenerPalabraVez(contadorStop));
        tvOnDestroy.setText("onDestroy() → " + textoEjecutado + " " + contadorDestroy + " " + obtenerPalabraVez(contadorDestroy));
    }


    //Para contar y mostrar en pantalla cuántas veces la aplicación cambia de estado
    @Override
    protected void onStart() {
        super.onStart();
        contadorStart++;
        actualizarPantalla();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        contadorRestart++;
        actualizarPantalla();
    }

    @Override
    protected void onResume() {
        super.onResume();
        contadorResume++;
        actualizarPantalla();
    }

    @Override
    protected void onPause() {
        super.onPause();
        contadorPause++;
        actualizarPantalla();
    }

    @Override
    protected void onStop() {
        super.onStop();
        contadorStop++;
        actualizarPantalla();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        contadorDestroy++;
        actualizarPantalla();
    }
}