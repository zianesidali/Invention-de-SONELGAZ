package com.example.sonelgazintervention;



import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AffecterInterventionActivity extends AppCompatActivity {

    private Spinner spinnerInter, spinnerTech;
    private DatabaseHelper dbHelper;
    private ArrayList<Integer> listIds;
    private ArrayList<String> listInterNames;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affecter);

        spinnerInter = findViewById(R.id.spinner_inter_a_affecter);
        spinnerTech = findViewById(R.id.spinner_tech_dispo);
        dbHelper = new DatabaseHelper(this);

        listIds = new ArrayList<>();
        listInterNames = new ArrayList<>();

        
        chargerInterventionsRecues();

        ArrayList<String> techs = new ArrayList<>();
        techs.add("tech1");
        techs.add("tech2");
        ArrayAdapter<String> adapterTech = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, techs);
        spinnerTech.setAdapter(adapterTech);

        findViewById(R.id.btn_valider_affectation).setOnClickListener(v -> {
            if (listIds.isEmpty()) {
                Toast.makeText(this, "Aucune intervention à affecter", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedPos = spinnerInter.getSelectedItemPosition();
            int idInter = listIds.get(selectedPos);
            String nomTech = spinnerTech.getSelectedItem().toString();

            dbHelper.affecterTechnicien(idInter, nomTech);

            Toast.makeText(this, "Mission affectée à " + nomTech, Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void chargerInterventionsRecues() {
        
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT id, numero, client FROM interventions WHERE etat = 'Reçue'", null);

        while (cursor.moveToNext()) {
            listIds.add(cursor.getInt(0));
            listInterNames.add("N°" + cursor.getString(1) + " - " + cursor.getString(2));
        }
        cursor.close();

        ArrayAdapter<String> adapterInter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listInterNames);
        spinnerInter.setAdapter(adapterInter);
    }
}