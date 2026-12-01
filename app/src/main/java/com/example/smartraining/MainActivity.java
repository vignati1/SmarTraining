package com.example.smartraining;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class MainActivity extends AppCompatActivity {

    ListView lvStorico;
    TextView tvVuoto;
    Button btnNuovo;
    ArrayAdapter<String> adapter;
    ArrayList<String> righe = new ArrayList<String>();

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

        lvStorico = findViewById(R.id.lvStorico);
        tvVuoto = findViewById(R.id.tvVuoto);
        btnNuovo = findViewById(R.id.btnNuovo);

        adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, righe);
        lvStorico.setAdapter(adapter);

        btnNuovo.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Dati.data = "";
                Dati.inizio = "";
                Dati.fine = "";
                Dati.esercizi.clear();
                Intent i = new Intent(MainActivity.this, allenamentoActivity.class);
                startActivity(i);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        caricaStorico();
    }

    void caricaStorico() {
        righe.clear();
        try {
            FileInputStream fis = openFileInput("allenamenti.csv");
            BufferedReader br = new BufferedReader(new InputStreamReader(fis));
            String riga = br.readLine();
            while (riga != null) {
                StringTokenizer st = new StringTokenizer(riga, ";");
                String data = st.nextToken();
                String inizio = st.nextToken();
                String fine = st.nextToken();
                String elenco = st.nextToken();

                String voce = data + "   " + inizio + " - " + fine;
                StringTokenizer se = new StringTokenizer(elenco, "|");
                while (se.hasMoreTokens()) {
                    voce = voce + "\n• " + se.nextToken();
                }
                righe.add(0, voce);
                riga = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException e) {
            // il file non esiste ancora: nessun allenamento salvato
        } catch (IOException e) {
            e.printStackTrace();
        }
        adapter.notifyDataSetChanged();

        if (righe.size() == 0) {
            tvVuoto.setVisibility(View.VISIBLE);
        } else {
            tvVuoto.setVisibility(View.GONE);
        }
    }
}