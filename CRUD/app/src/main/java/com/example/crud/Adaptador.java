package com.example.crud;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class Adaptador extends BaseAdapter {
    Context contexto;
    ArrayList<Modelo> lista;

    public Adaptador(Context context, ArrayList<Modelo> list) {
        this.contexto = context;
        this.lista = list;
    }

    @Override
    public int getCount() { return lista.size(); }

    @Override
    public Object getItem(int position) { return lista.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(contexto).inflate(R.layout.list_item, parent, false);

        ImageView imagen = view.findViewById(R.id.imagenmostar);
        TextView titulo = view.findViewById(R.id.titulotexto);
        TextView subtitulo = view.findViewById(R.id.subtitulotexto);

        Modelo item = lista.get(position);

        imagen.setImageResource(item.getImagen());
        titulo.setText(item.getTitulo());
        subtitulo.setText(item.getSubtitulo());

        return view;
    }
}