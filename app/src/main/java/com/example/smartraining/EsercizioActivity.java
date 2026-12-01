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
        ArrayList<String> nomi = new ArrayList<>();
        try {
            InputStream is = getAssets().open("Esercizi.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String riga = br.readLine();
            while (riga != null) {
                if (!riga.trim().isEmpty()) {
                    String[] parti = riga.split(";");
                    if (parti.length > 0) {
                        nomi.add(parti[0].trim());
                    }
                }
                riga = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, nomi);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spEsercizi.setAdapter(adapter);
    }

    void avviaRecupero() {
        String testo = etRecupero.getText().toString().trim();
        if (testo.isEmpty()) {
            Toast.makeText(this, "Inserisci il tempo di recupero", Toast.LENGTH_SHORT).show();
        } else {
            try {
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
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Tempo di recupero non valido", Toast.LENGTH_SHORT).show();
            }
        }
    }

    void salvaEsercizio() {
        String sSerie = etSerie.getText().toString().trim();
        String sRip = etRipetizioni.getText().toString().trim();
        String sPeso = etPeso.getText().toString().trim();
        String sRec = etRecupero.getText().toString().trim();

        if (sSerie.isEmpty() || sRip.isEmpty() || sPeso.isEmpty() || sRec.isEmpty()) {
            Toast.makeText(this, "Compila tutti i campi", Toast.LENGTH_SHORT).show();
        } else if (spEsercizi.getSelectedItem() == null) {
            Toast.makeText(this, "Seleziona un esercizio", Toast.LENGTH_SHORT).show();
        } else {
            try {
                String nome = spEsercizi.getSelectedItem().toString();
                int serie = Integer.parseInt(sSerie);
                int rip = Integer.parseInt(sRip);
                int peso = Integer.parseInt(sPeso);
                int rec = Integer.parseInt(sRec);

                EsercizioSvolto e = new EsercizioSvolto(nome, serie, rip, peso, rec);
                Dati.esercizi.add(e);
                Toast.makeText(this, "Esercizio salvato", Toast.LENGTH_SHORT).show();
                finish();
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Inserisci valori numerici validi", Toast.LENGTH_SHORT).show();
            }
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