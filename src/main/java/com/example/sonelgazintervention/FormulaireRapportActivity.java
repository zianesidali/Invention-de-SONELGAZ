package com.example.sonelgazintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FormulaireRapportActivity extends AppCompatActivity {

    private EditText etRapport;
    private TextView tvDetail;
    private DatabaseHelper dbHelper;
    private int idIntervention;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rapport);

        etRapport = findViewById(R.id.et_rapport_texte);
        tvDetail = findViewById(R.id.tv_detail_mission);
        dbHelper = new DatabaseHelper(this);

        idIntervention = getIntent().getIntExtra("INTERVENTION_ID", -1);
        tvDetail.setText("Mise à jour de l'intervention ID : " + idIntervention);

        findViewById(R.id.btn_envoyer_rapport).setOnClickListener(v -> {
            String messageRapport = etRapport.getText().toString().trim();

            if (messageRapport.isEmpty()) {
                Toast.makeText(this, "Veuillez saisir vos observations", Toast.LENGTH_SHORT).show();
            } else {
                
                dbHelper.updateEtat(idIntervention, "Terminée", messageRapport);

                

                Toast.makeText(this, "Rapport envoyé. Mission terminée !", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(FormulaireRapportActivity.this, ConfirmationRapportActivity.class);
                startActivity(intent);
                finish(); 
            }
        });
    }
}