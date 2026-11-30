package com.example.sonelgazintervention;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ChangerEtatActivity extends AppCompatActivity {

    private Spinner spinnerInter;
    private RadioGroup rgStatus;
    private DatabaseHelper dbHelper;
    private ArrayList<Integer> listIds;
    private ArrayList<String> listDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_changer_etat);

        spinnerInter = findViewById(R.id.spinner_inter_status);
        rgStatus = findViewById(R.id.rg_new_status);
        dbHelper = new DatabaseHelper(this);
        listIds = new ArrayList<>();
        listDisplay = new ArrayList<>();

        chargerSpinner();

        findViewById(R.id.btn_confirm_status).setOnClickListener(v -> {
            int selectedPos = spinnerInter.getSelectedItemPosition();
            int selectedRbId = rgStatus.getCheckedRadioButtonId();

            if (selectedPos == -1 || selectedRbId == -1) {
                Toast.makeText(this, "Sélectionnez une intervention et un état", Toast.LENGTH_SHORT).show();
                return;
            }

            int idInter = listIds.get(selectedPos);
            RadioButton rb = findViewById(selectedRbId);
            String nouvelEtat = rb.getText().toString();

            dbHelper.updateEtat(idInter, nouvelEtat, null);

            Toast.makeText(this, "Statut mis à jour : " + nouvelEtat, Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void chargerSpinner() {
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery("SELECT id, numero, client FROM interventions", null);

        while (cursor.moveToNext()) {
            listIds.add(cursor.getInt(0)); 
            listDisplay.add("N°" + cursor.getString(1) + " - " + cursor.getString(2)); 
        }
        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listDisplay);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerInter.setAdapter(adapter);
    }
}