package com.example.sonelgazintervention;


import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListeInterventionsTechActivity extends AppCompatActivity {

    private ListView lvMissions;
    private DatabaseHelper dbHelper;
    private ArrayList<String> listItems;
    private ArrayList<Integer> listIds; 

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_interventions_tech);

        lvMissions = findViewById(R.id.lv_missions_tech);
        dbHelper = new DatabaseHelper(this);
        listItems = new ArrayList<>();
        listIds = new ArrayList<>();

        String techName = getIntent().getStringExtra("TECH_NAME");

        chargerDonnees(techName);

        lvMissions.setOnItemClickListener((parent, view, position, id) -> {
            int idIntervention = listIds.get(position);
            Intent intent = new Intent(this, FormulaireRapportActivity.class);
            intent.putExtra("INTERVENTION_ID", idIntervention);
            startActivity(intent);
        });
    }

    private void chargerDonnees(String tech) {
        Cursor cursor = dbHelper.getInterventionsByTech(tech);

        if (cursor.getCount() == 0) {
            Toast.makeText(this, "Aucune mission pour le moment", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                
                int id = cursor.getInt(0);
                String info = "N°: " + cursor.getString(1) + "\nClient: " + cursor.getString(2) + " [" + cursor.getString(5) + "]";

                listIds.add(id);
                listItems.add(info);
            }
            ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listItems);
            lvMissions.setAdapter(adapter);
        }
        cursor.close();
    }
}