package com.example.crud;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<Modelo> lista;
    Adaptador adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listita);

        lista = new ArrayList<>();

        lista.add(new Modelo(R.drawable.deporte1, "Deporte 1", "Subtitulo de deporte 1"));
        lista.add(new Modelo(R.drawable.deporte2, "Deporte 2", "Subtitulo de deporte 2"));

        adapter = new Adaptador(this, lista);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0){
                    Intent intento = new Intent(MainActivity.this, ProductoActivity.class);
                    startActivity(intento);
                } else
                    if (position == 1){
                        Intent intento = new Intent(MainActivity.this, MenuPuntitos.class);
                        startActivity(intento);
                    }
            }
        });
    }
}