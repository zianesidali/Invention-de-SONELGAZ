package com.example.sonelgazintervention;

import static com.example.sonelgazintervention.DatabaseHelper.I_ETAT;
import static com.example.sonelgazintervention.DatabaseHelper.I_ID;
import static com.example.sonelgazintervention.DatabaseHelper.I_NUM;
import static com.example.sonelgazintervention.DatabaseHelper.I_RAPPORT;
import static com.example.sonelgazintervention.DatabaseHelper.TABLE_INTER;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SuperviseurActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private TextView tvMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_superviseur);

        TextView tvWelcome = findViewById(R.id.tv_welcome_sup);
        String user = getIntent().getStringExtra("USER_NAME");
        tvWelcome.setText("Bienvenue, " + user);

        findViewById(R.id.btn_vers_saisie).setOnClickListener(v -> {
            startActivity(new Intent(this, SaisieActivity.class));
        });

        findViewById(R.id.btn_vers_affecter).setOnClickListener(v -> {
            startActivity(new Intent(this, AffecterInterventionActivity.class));
        });

        findViewById(R.id.btn_vers_etat).setOnClickListener(v -> {
            startActivity(new Intent(this, ChangerEtatActivity.class));
        });

        findViewById(R.id.btn_vers_compte_sup).setOnClickListener(v -> {
            Intent intent = new Intent(this, MonCompteActivity.class);
            intent.putExtra("USER_NAME", user);
            startActivity(intent);
        });
        dbHelper = new DatabaseHelper(this);
        tvMessage = findViewById(R.id.tv_dernier_message);



        afficherDernierRapport();

    }
    @Override
    protected void onResume() {
        super.onResume();

        afficherDernierRapport();
    }

    private void afficherDernierRapport() {

        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT " + I_NUM + ", " + I_RAPPORT + " FROM " + TABLE_INTER +
                        " WHERE " + I_ETAT + " = 'Terminée' ORDER BY " + I_ID + " DESC LIMIT 1", null);

        if (cursor != null && cursor.moveToFirst()) {
            String numInter = cursor.getString(0);
            String contenuRapport = cursor.getString(1);

            if (contenuRapport != null && !contenuRapport.isEmpty()) {
                tvMessage.setText("Dernier Rapport (N°" + numInter + ") : " + contenuRapport);
            } else {
                tvMessage.setText("Intervention N°" + numInter + " terminée (sans texte).");
            }
        } else {
            tvMessage.setText("Aucun rapport reçu pour le moment.");
        }
        if (cursor != null) cursor.close();
    }
}