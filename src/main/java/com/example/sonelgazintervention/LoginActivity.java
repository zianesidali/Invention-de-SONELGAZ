package com.example.sonelgazintervention;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etLogin, etPassword;
    private Button btnConnecter;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etLogin = findViewById(R.id.et_login);
        etPassword = findViewById(R.id.et_password);
        btnConnecter = findViewById(R.id.btn_connecter);

        dbHelper = new DatabaseHelper(this);

        btnConnecter.setOnClickListener(v -> {
            String loginSaisi = etLogin.getText().toString().trim();
            String mdpSaisi = etPassword.getText().toString().trim();

            if (loginSaisi.isEmpty() || mdpSaisi.isEmpty()) {
                Toast.makeText(this, "Champs obligatoires", Toast.LENGTH_SHORT).show();
                return;
            }

            String role = dbHelper.checkUserRole(loginSaisi, mdpSaisi);

            if (role != null) {
                Intent intent;
                if (role.equals("superviseur")) {
                    intent = new Intent(LoginActivity.this, SuperviseurActivity.class);
                } else {
                    intent = new Intent(LoginActivity.this, TechnicienActivity.class);
                }

                intent.putExtra("USER_NAME", loginSaisi);
                startActivity(intent);
                finish(); 
            } else {
                Toast.makeText(this, "Erreur : Login ou MDP incorrect", Toast.LENGTH_LONG).show();
            }
        });
    }
}