package com.example.ux_aol_chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.PopupMenu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class branchPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_branch_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageButton menuBtn = findViewById(R.id.imageButton2);
        menuBtn.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(branchPage.this, menuBtn);
            popup.getMenu().add(0, 1, 0, "Home");
            popup.getMenu().add(0, 2, 1, "Our Menu");
            popup.getMenu().add(0, 3, 2, "Log Out");
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == 1) {
                    startActivity(new Intent(branchPage.this, Home.class));
                } else if (item.getItemId() == 2) {
                    startActivity(new Intent(branchPage.this, itemPage.class));
                } else if (item.getItemId() == 3) {
                    Intent i = new Intent(branchPage.this, MainActivity.class);
                    i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                }
                return true;
            });
            popup.show();
        });
    }
}