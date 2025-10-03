package com.example.apjj4ptweterynarz;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    String zwierze = "kot";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ArrayList<String> zwierzeta = new ArrayList<>();
        zwierzeta.add("pies");
        zwierzeta.add("kot");
        zwierzeta.add("świnka morska");
        ListView listView = findViewById(R.id.listViewZwierzeta);
        SeekBar seekBar = findViewById(R.id.seekBar);
        TextView textviewWiek = findViewById(R.id.textView2);
        EditText edittextImieNazwisko = findViewById(R.id.imie);
        EditText editTextCzas = findViewById(R.id.czas);
        Button button = findViewById(R.id.button);
        ArrayAdapter<String> arrayAdapter =new ArrayAdapter<>(
                MainActivity.this,
                android.R.layout.simple_list_item_1,
                zwierzeta);
        listView.setAdapter(arrayAdapter);
        int[]wiek = new int[]{18,20,9};
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        Toast.makeText(MainActivity.this, "kliknieto wiek "+wiek[i], Toast.LENGTH_SHORT).show();
                        seekBar.setMax(wiek[i]);
                        zwierze = zwierzeta.get(i);

                    }
                }
        );
        seekBar.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        textviewWiek.setText("ile ma lat? "+i);
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                       String komunikat = edittextImieNazwisko.getText().toString()
                               +", "+editTextCzas.getText().toString()
                               +", "+zwierze;
                        Toast.makeText(MainActivity.this, komunikat, Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }
}