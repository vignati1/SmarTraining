package com.example.smartraining;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class EsercizioActivity extends AppCompatActivity {

    Spinner spEsercizi;
    EditText etSerie, etRipetizioni, etPeso, etRecupero;
    TextView tvTimer;
    Button btnRecupero, btnSalva;
    CountDownTimer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_esercizio);

        spEsercizi = findViewById(R.id.spEsercizi);
        etSerie = findViewById(R.id.etSerie);
        etRipetizioni = findViewById(R.id.etRipetizioni);
        etPeso = findViewById(R.id.etPeso);
        etRecupero = findViewById(R.id.etRecupero);
        tvTimer = findViewById(R.id.tvTimer);
        btnRecupero = findViewById(R.id.btnRecupero);
        btnSalva = findViewById(R.id.btnSalva);

        caricaEsercizi();

        btnRecupero.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                avviaRecupero();
            }
        });

        btnSalva.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                salvaEsercizio();
            }
        });
    }

    void caricaEsercizi() {
        ArrayList<String> nomi = new ArrayList<String>();
        try {
            InputStream is = getAssets().open("esercizi.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String riga = br.readLine();
            while (riga != null) {
                StringTokenizer st = new StringTokenizer(riga, ";");
                String nome = st.nextToken();
                nomi.add(nome);
                riga = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(
                this, android.R.layout.simple_spinner_item, nomi);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEsercizi.setAdapter(adapter);
    }

    void avviaRecupero() {
        String testo = etRecupero.getText().toString();
        if (testo.length() == 0) {
            Toast.makeText(this, "Inserisci il tempo di recupero", Toast.LENGTH_SHORT).show();
        } else {
            int secondi = Integer.parseInt(testo);
            if (timer != null) {
                timer.cancel();
            }
            timer = new CountDownTimer(secondi * 1000L, 1000) {
                public void onTick(long millis) {
                    tvTimer.setText("Recupero: " + (millis / 1000) + " s");
                }
                public void onFinish() {
                    tvTimer.setText("Via con la prossima serie!");
                }
            };
            timer.start();
        }
    }

    void salvaEsercizio() {
        String sSerie = etSerie.getText().toString();
        String sRip = etRipetizioni.getText().toString();
        String sPeso = etPeso.getText().toString();
        String sRec = etRecupero.getText().toString();

        if (sSerie.length() == 0 || sRip.length() == 0 || sPeso.length() == 0 || sRec.length() == 0) {
            Toast.makeText(this, "Compila tutti i campi", Toast.LENGTH_SHORT).show();
        } else {
            String nome = spEsercizi.getSelectedItem().toString();
            int serie = Integer.parseInt(sSerie);
            int rip = Integer.parseInt(sRip);
            int peso = Integer.parseInt(sPeso);
            int rec = Integer.parseInt(sRec);

            EsercizioSvolto e = new EsercizioSvolto(nome, serie, rip, peso, rec);
            Dati.esercizi.add(e);
            Toast.makeText(this, "Esercizio salvato", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }
}