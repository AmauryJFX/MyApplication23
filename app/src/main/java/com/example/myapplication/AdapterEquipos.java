package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class AdapterEquipos extends BaseAdapter {

    Context context;
    String lista_equipos[];
    String lista_campeonatos[];
    int lista_imagenes[];
    LayoutInflater inflater;

    public AdapterEquipos(Context context, String[] lista_equipos, String[] lista_campeonatos, int[] lista_imagenes) {
        this.context = context;
        this.lista_equipos = lista_equipos;
        this.lista_campeonatos = lista_campeonatos;
        this.lista_imagenes = lista_imagenes;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return lista_campeonatos.length;
    }

    @Override
    public Object getItem(int position) {
        return lista_equipos[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        convertView = inflater.inflate(R.layout.fragment_imagenes, null);

        TextView nombre_equipos;
        TextView campeonatos;
        ImageView imagen;

        nombre_equipos = convertView.findViewById(R.id.nombre_equipo);
        campeonatos = convertView.findViewById(R.id.campeonatos);
        imagen = convertView.findViewById(R.id.imagen);

        nombre_equipos.setText(lista_equipos[position]);
        campeonatos.setText(lista_campeonatos[position]);
        imagen.setImageResource(lista_imagenes[position]);
        return convertView;
    }
}
