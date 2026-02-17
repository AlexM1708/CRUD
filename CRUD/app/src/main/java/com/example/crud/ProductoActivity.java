package com.example.crud;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProductoActivity extends AppCompatActivity {

    private EditText et_id, et_nombre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_producto); // Usamos tu XML existente

        et_id = findViewById(R.id.et_id);
        et_nombre = findViewById(R.id.et_nombre);

        // El botón Agregar en tu XML ya tiene el ID btn_agregar
        findViewById(R.id.btn_agregar).setOnClickListener(v -> Registrar());
        findViewById(R.id.btn_buscar).setOnClickListener(v -> Buscar());
        findViewById(R.id.btn_eliminar).setOnClickListener(v -> Eliminar());
    }

    public void Registrar() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase BaseDeDatos = admin.getWritableDatabase();

        String codigo = et_id.getText().toString();
        String descripcion = et_nombre.getText().toString();

        if (!codigo.isEmpty() && !descripcion.isEmpty()) {
            ContentValues registro = new ContentValues();
            registro.put("codigo", codigo);
            registro.put("descripcion", descripcion);

            BaseDeDatos.insert("articulos", null, registro);
            BaseDeDatos.close();

            et_id.setText("");
            et_nombre.setText("");
            Toast.makeText(this, "Producto registrado", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Debes llenar todos los campos", Toast.LENGTH_SHORT).show();
        }
    }

    public void Buscar() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase BaseDeDatos = admin.getReadableDatabase();

        String codigo = et_id.getText().toString();

        if (!codigo.isEmpty()) {
            Cursor fila = BaseDeDatos.rawQuery("select descripcion from articulos where codigo =" + codigo, null);

            if (fila.moveToFirst()) {
                et_nombre.setText(fila.getString(0));
                BaseDeDatos.close();
            } else {
                Toast.makeText(this, "No existe el producto", Toast.LENGTH_SHORT).show();
                BaseDeDatos.close();
            }
        } else {
            Toast.makeText(this, "Introduce el ID para buscar", Toast.LENGTH_SHORT).show();
        }
    }

    public void Eliminar() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase BaseDeDatos = admin.getWritableDatabase();

        String codigo = et_id.getText().toString();

        if (!codigo.isEmpty()) {
            int cantidad = BaseDeDatos.delete("articulos", "codigo=" + codigo, null);
            BaseDeDatos.close();
            et_id.setText("");
            et_nombre.setText("");

            if (cantidad == 1) {
                Toast.makeText(this, "Producto eliminado", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "El producto no existe", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Introduce el ID para eliminar", Toast.LENGTH_SHORT).show();
        }
    }
}