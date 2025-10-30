package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Deportes extends AppCompatActivity implements AdapterView.OnItemClickListener {

    ListView list_view;

    String lista_equipos[] = {
            "Astros",
            "Rangers",
            "Yankees",
            "Dodgers",
            "Athletics",
            "Red Sox",
            "Nationals",
            "Cubs",
            "Cardinals",
            "Giants"
    };

    String lista_capeonatos[] = {
            "2",
            "1",
            "27",
            "8",
            "9",
            "9",
            "1",
            "11",
            "3",
            "8"
    };

    int lista_imagenes[] = {
            R.drawable.img,
            R.drawable.img_1,
            R.drawable.img_2,
            R.drawable.img_3,
            R.drawable.img_4,
            R.drawable.img_5,
            R.drawable.img_6,
            R.drawable.img_7,
            R.drawable.img_8,
            R.drawable.img_9
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_deportes);

        list_view = findViewById(R.id.list_view);

        AdapterEquipos adapter = new AdapterEquipos(
                getApplicationContext(),
                lista_equipos,
                lista_capeonatos,
                lista_imagenes);

        list_view.setAdapter(adapter);
        list_view.setOnItemClickListener(this);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Toast.makeText(this,
                lista_equipos[position] + ": " + lista_capeonatos[position] + " campeonatos",
                Toast.LENGTH_SHORT).show();
    }
}