package com.example.myapplication;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavAction;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

public class Fragment2 extends Fragment implements View.OnClickListener {

    Button btn1, btn3;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_2, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        btn1 = view.findViewById(R.id.btn_fragment_1);
        btn3 = view.findViewById(R.id.btn_fragment_3);

        btn1.setOnClickListener(this);
        btn3.setOnClickListener(this);

        super.onViewCreated(view, savedInstanceState);
    }

    @Override
    public void onClick(View v) {
        String cadena = ((Button)v).getText().toString();
        if(cadena.equals("Fragment 1")){
            Navigation.findNavController(v).navigate(R.id.action_fragment2_to_fragment1);
        }
        else{
            if(cadena.equals("Fragment 3")){
                Navigation.findNavController(v).navigate(R.id.action_fragment2_to_fragment3);
            }
        }
    }
}