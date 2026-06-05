package com.example.ux_aol_chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Register extends AppCompatActivity {

    EditText username_et, password_et, confirmPassword_et;
    Button createAccount_btn;
    TextView signIn_link;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        username_et = findViewById(R.id.reg_username_et);
        password_et = findViewById(R.id.reg_password_et);
        confirmPassword_et = findViewById(R.id.reg_confirm_password_et);
        createAccount_btn = findViewById(R.id.createAccount_btn);
        signIn_link = findViewById(R.id.signIn_link);

        createAccount_btn.setOnClickListener(v -> {
            String username = username_et.getText().toString().trim();
            String password = password_et.getText().toString().trim();
            String confirmPassword = confirmPassword_et.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            } else if (username.length() <= 6) {
                Toast.makeText(this, "Username must be more than 6 characters", Toast.LENGTH_SHORT).show();
            } else if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            } else {
                Intent i = new Intent(Register.this, Home.class);
                i.putExtra("username", username);
                startActivity(i);
                finish();
            }
        });

        signIn_link.setOnClickListener(v -> {
            Intent i = new Intent(Register.this, MainActivity.class);
            startActivity(i);
            finish();
        });
    }
}