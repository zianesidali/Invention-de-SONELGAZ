package com.example.sonelgazintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MonCompteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mon_compte);

        TextView tvUser = findViewById(R.id.tv_username);
        TextView tvRole = findViewById(R.id.tv_user_role);
        Button btnLogout = findViewById(R.id.btn_logout);

        String login = getIntent().getStringExtra("USER_NAME");
        tvUser.setText("Identifiant : " + login);

        
        tvRole.setText("Session active : Sonelgaz Mobile");

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(MonCompteActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}