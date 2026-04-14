package com.example.conversion;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ConversionTemperature extends AppCompatActivity {

    EditText edtTemp;
    TextView resultTemp;
    RadioButton radioCtoF, radioFtoC;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conversion_temperature);

        // 🔹 Liaison XML
        edtTemp = findViewById(R.id.edit_temp);
        resultTemp = findViewById(R.id.result_temp);
        radioCtoF = findViewById(R.id.radio_c_to_f);
        radioFtoC = findViewById(R.id.radio_f_to_c);
    }

    // 🔥 Méthode appelée par bouton
    public void convertirTemp(View v){

        // ⚠️ Champ vide
        if (edtTemp.getText().toString().isEmpty()){
            new AlertDialog.Builder(this)
                    .setTitle("Erreur")
                    .setMessage("Champ vide !")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        float valeur = Float.parseFloat(edtTemp.getText().toString());
        float res;

        // 🔹 Conversion
        if (radioCtoF.isChecked()){
            res = (9f/5f) * valeur + 32;
        } else if (radioFtoC.isChecked()){
            res = (5f/9f) * (valeur - 32);
        } else {
            Toast.makeText(this, "Choisir une conversion", Toast.LENGTH_SHORT).show();
            return;
        }

        // 🔹 Affichage
        resultTemp.setText(String.valueOf(res));
    }
}