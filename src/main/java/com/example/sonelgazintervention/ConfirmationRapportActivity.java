package com.example.sonelgazintervention;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationRapportActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation_rapport);

        TextView tvMsg = findViewById(R.id.tv_msg_confirmation);
        Button btnRetour = findViewById(R.id.btn_retour_menu);

        String nomSup = "M. le Superviseur";
        tvMsg.setText("Le rapport de l'intervention a bien été enregistré et envoyé à " + nomSup);

        btnRetour.setOnClickListener(v -> {
            Intent intent = new Intent(this, TechnicienActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}