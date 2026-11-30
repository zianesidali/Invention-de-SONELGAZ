package com.example.sonelgazintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TechnicienActivity extends AppCompatActivity {

    private String loginTech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_technicien);


        loginTech = getIntent().getStringExtra("USER_NAME");
        TextView tvWelcome = findViewById(R.id.tv_welcome_tech);
        tvWelcome.setText("Technicien : " + loginTech);


        findViewById(R.id.btn_mes_interventions).setOnClickListener(v -> {
            Intent intent = new Intent(this, ListeInterventionsTechActivity.class);
            intent.putExtra("TECH_NAME", loginTech);
            startActivity(intent);
        });


        findViewById(R.id.btn_mon_compte_tech).setOnClickListener(v -> {
            Intent intent = new Intent(this, MonCompteActivity.class);
            intent.putExtra("USER_NAME", loginTech);
            startActivity(intent);
        });
    }
}