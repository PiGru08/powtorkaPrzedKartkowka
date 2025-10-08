package com.example.powtorkaprzedkartkowka;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private EditText editTextLiczba;
    private RadioButton radioButtonSumaCyfr;
    private RadioButton radioButtonSilnia;
    private RadioButton radioButtonIleDzielnikow;
    private Button buttonOblicz;
    private EditText editTextLiczba2;
    private TextView textViewWynik;
    private Spinner spinner;
    private Button buttonObliczSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        editTextLiczba = findViewById(R.id.editTextLiczba);
        radioButtonSumaCyfr = findViewById(R.id.radioButtonSumaCyfr);
        radioButtonSilnia = findViewById(R.id.radioButtonSilnia);
        radioButtonIleDzielnikow = findViewById(R.id.radioButtonIleDzielnikow);
        buttonOblicz = findViewById(R.id.buttonOblicz);
        textViewWynik = findViewById(R.id.textViewWynik);
        spinner = findViewById(R.id.spinner);
        editTextLiczba2 = findViewById(R.id.editTextLiczba2);
        buttonObliczSpinner = findViewById(R.id.buttonObliczSpinner);
        buttonOblicz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int liczba = Integer.parseInt(editTextLiczba.getText().toString());

                if(radioButtonSumaCyfr.isChecked()){
                    textViewWynik.setText("Suma cyfr wynosi: "+ sumaCyfr(liczba));
                }else if(radioButtonSilnia.isChecked()){
                    textViewWynik.setText("Silnina wynosi: "+ silnia(liczba));
                }else if(radioButtonIleDzielnikow.isChecked()){
                    textViewWynik.setText("Liczba dzielników liczby: "+ ileDzielnikow(liczba));
                }

            }
        });
        buttonObliczSpinner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int liczba = Integer.parseInt(editTextLiczba.getText().toString());
                int liczba2 = Integer.parseInt(editTextLiczba2.getText().toString());
               String opcjaSpinera = spinner.getSelectedItem().toString();
               if(opcjaSpinera.equals("NWW")){
                   textViewWynik.setText("NWW wynosi: "+ obliczNWW(liczba,liczba2));
               }else if(opcjaSpinera.equals("NWD")) {
                   textViewWynik.setText("NWD wynosi: "+ obliczNWD(liczba,liczba2));
               }else if(opcjaSpinera.equals("POTEGOWANIE")){
                   textViewWynik.setText("Potega wynosi: "+ potegowanie(liczba,liczba2));
               }

            }
        });

    }
    private int sumaCyfr(int liczba){
        int suma = 0;
        while (liczba>0){
            int cyfra = liczba % 10;
            liczba = liczba / 10;
            suma = suma + cyfra;
        }
        return suma;
    }
    private int silnia(int liczba){
        int wynik = 1;
        for (int i = 2; i <= liczba ; i++) {
            wynik *= i;
        }
        return wynik;
    }
    private int ileDzielnikow(int liczba) {
        int licznikDzielnikow = 0;
        for (int i = 1; i * i <= liczba; i++) {
            if (liczba % i == 0) {
                if (i * i == liczba) {
                    licznikDzielnikow += 1;
                } else {
                    licznikDzielnikow += 2;
                }
            }
        }
        return licznikDzielnikow;
    }
    private int obliczNWD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }


    private int obliczNWW(int a, int b) {
        return (a * b) / obliczNWD(a, b);
    }

    private int potegowanie(int podstawa, int wykladnik) {
        if (wykladnik == 0) {
            return 1;
        }
        if (wykladnik < 0) {
            wykladnik *= -wykladnik;
        }

        int wynik = 1;
        for (int i = 0; i < wykladnik; i++) {
            wynik *= podstawa;
        }

        return wynik;
    }
}
