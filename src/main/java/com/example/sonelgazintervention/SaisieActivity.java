package com.example.sonelgazintervention;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SaisieActivity extends AppCompatActivity {

    private EditText etNum, etClient, etLieu;
    private Spinner spinnerType;
    private Button btnValider;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saisie);

        dbHelper = new DatabaseHelper(this);

        etNum = findViewById(R.id.et_num);
        etClient = findViewById(R.id.et_client);
        etLieu = findViewById(R.id.et_lieu);
        spinnerType = findViewById(R.id.spinner_type);
        btnValider = findViewById(R.id.btn_valider_saisie);

        btnValider.setOnClickListener(v -> {
            String num = etNum.getText().toString().trim();
            String client = etClient.getText().toString().trim();
            String type = spinnerType.getSelectedItem().toString();
            String lieu = etLieu.getText().toString().trim();

            if (num.isEmpty() || client.isEmpty() || lieu.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            } else {
                boolean isInserted = dbHelper.insertIntervention(num, client, type, lieu);

                if (isInserted) {
                    Toast.makeText(this, "Intervention N°" + num + " enregistrée avec succès", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(this, "Erreur lors de la sauvegarde", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}