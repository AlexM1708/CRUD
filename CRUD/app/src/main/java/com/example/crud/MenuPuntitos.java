package com.example.crud;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentTransaction;

public class MenuPuntitos extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.menupuntitos);

        Toolbar toolbar = findViewById(R.id.barra);
        setSupportActionBar(toolbar);

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menusito) {
        getMenuInflater().inflate(R.menu.menu, menusito);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.saludo) {
            Toast.makeText(this, "Saludo", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.otrosaludo) {
            Toast.makeText(this, "Otro saludo", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
