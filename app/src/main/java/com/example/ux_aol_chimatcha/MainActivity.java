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

public class MainActivity extends AppCompatActivity {

    EditText username_et, password_et;
    Button signIn_btn;
    TextView register_link;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        username_et = findViewById(R.id.username_et);
        password_et = findViewById(R.id.password_et);
        signIn_btn = findViewById(R.id.signIn_btn);
        register_link = findViewById(R.id.register_link);

        signIn_btn.setOnClickListener(v -> {
            String username = username_et.getText().toString().trim();
            String password = password_et.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in username and password", Toast.LENGTH_SHORT).show();
            } else if (username.length() <= 6) {
                Toast.makeText(this, "Username must be more than 6 characters", Toast.LENGTH_SHORT).show();
            } else {
                Intent i = new Intent(MainActivity.this, Home.class);
                i.putExtra("username", username);
                startActivity(i);
                finish();
            }
        });

        register_link.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, Register.class);
            startActivity(i);
        });
    }
}