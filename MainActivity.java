package com.example.kartak;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;

import com.example.kartak.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayAdapter<Sprawdzian> adapter;
    ArrayAdapter<String> subjectsAdapter;
    ArrayList<Sprawdzian> sprawdziany;
    String[] subjects;
    ActivityMainBinding binding;
    int doNapisania;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        super.onCreate(savedInstanceState);
        setContentView(view);
        sprawdziany = new ArrayList<>();
        subjects = new String[]{"Math", "Phisic", "Musik"};
        adapter = new ArrayAdapter<Sprawdzian>(this, android.R.layout.simple_list_item_1,sprawdziany);
        subjectsAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,subjects);
        binding.list.setAdapter(adapter);
        binding.subj.setAdapter(subjectsAdapter);
        binding.list.setOnItemClickListener((adapterView, view1, i, l) -> Clicked(i));
        Show();
        binding.add.setOnClickListener(view1 -> Add());
    }

    private void Add() {
        if (!binding.subj.getSelectedItem().toString().equals("")&&!binding.day.getText().toString().equals("")&&!binding.month.getText().toString().equals("")&&!binding.year.getText().toString().equals(""))
        {
            sprawdziany.add(new Sprawdzian(binding.subj.getSelectedItem().toString(),Integer.parseInt(binding.day.getText().toString()) ,Integer.parseInt(binding.month.getText().toString()) ,Integer.parseInt(binding.year.getText().toString()) ));
        }
        Show();
    }

    private void Clicked(int i) {
        sprawdziany.get(i).napisany = !sprawdziany.get(i).napisany;
        Show();
    }

    private void Show() {
        doNapisania=0;
        for (Sprawdzian sprawdzian: sprawdziany) {
            if (!sprawdzian.napisany)
            {
                doNapisania++;
            }
        }
        binding.number.setText("Liczba sprawdzianów do napisania: "+String.valueOf(doNapisania));
        
        adapter.notifyDataSetChanged();
    }
}