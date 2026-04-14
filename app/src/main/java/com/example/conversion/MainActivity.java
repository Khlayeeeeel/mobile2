package com.example.conversion;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;

public class MainActivity extends AppCompatActivity {

    // 🔹 Déclarations
    EditText edt;
    TextView resultat;
    RadioButton radioDinarEuro, radioEuroDinar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // 🔹 Liaison avec XML
        edt = findViewById(R.id.edit_float);
        resultat = findViewById(R.id.resultat);
        radioDinarEuro = findViewById(R.id.radio_dinar_euro);
        radioEuroDinar = findViewById(R.id.radio_euro_dinar);
        registerForContextMenu(radioDinarEuro);
        registerForContextMenu(radioEuroDinar);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // 🔹 Conversion Dinar → Euro
    public float dinarToEuro(float d){
        return d * 0.3f; // taux exemple
    }

    // 🔹 Conversion Euro → Dinar
    public float euroToDinar(float e){
        return e * 3.3f; // taux exemple
    }

    //  Méthode appelée par le bouton
    public void convertir(View v){

        //  Vérifier si champ vide
        if (edt.getText().toString().isEmpty()){
            new AlertDialog.Builder(this)
                    .setTitle("Erreur")
                    .setMessage("Champ vide !")
                    .setPositiveButton("OK", null)
                    .show();
            return;
        }

        float valeur = Float.parseFloat(edt.getText().toString());
        float res;

        //  Vérifier quel radio est sélectionné
        if (radioDinarEuro.isChecked()){
            res = dinarToEuro(valeur);
        } else if (radioEuroDinar.isChecked()){
            res = euroToDinar(valeur);
        } else {
            Toast.makeText(this, "Choisir une conversion", Toast.LENGTH_SHORT).show();
            return;
        }

        //  Affichage résultat
        resultat.setText(String.valueOf(res));
    }
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Menu Conversion");

        menu.add(0, 1, 0, "Taux dinar → euro");
        menu.add(0, 2, 0, "Taux euro → dinar");
        menu.add(0, 3, 0, "Conversion Température");
        menu.add(0, 4, 0, "Quitter");
    }
    @Override
    public boolean onContextItemSelected(MenuItem item) {
        switch(item.getItemId()){
            case 1:
                Toast.makeText(this, "1 Dinar = 0.3 Euro", Toast.LENGTH_SHORT).show();
                return true;

            case 2:
                Toast.makeText(this, "1 Euro = 3.3 Dinar", Toast.LENGTH_SHORT).show();
                return true;

            case 3:
                startActivity(new Intent(this, ConversionTemperature.class));
                return true;

            case 4:
                finish();
                return true;
        }
        return super.onContextItemSelected(item);
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Conversion C <-> F");
        menu.add(0, 2, 0, "Quitter");
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch(item.getItemId()){
            case 1:
                startActivity(new Intent(this, ConversionTemperature.class));
                return true;

            case 2:
                finish();
                return true;
        }
        return super.onOptionsItemSelected(item);
    }
}