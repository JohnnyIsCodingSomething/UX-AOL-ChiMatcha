package com.example.ux_aol_chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class itemPage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Navigasi hamburger menu
        ImageButton menuBtn = findViewById(R.id.imageButton2);
        menuBtn.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(itemPage.this, menuBtn);
            popup.getMenu().add(0, 1, 0, "Home");
            popup.getMenu().add(0, 2, 1, "Branch");
            popup.getMenu().add(0, 3, 2, "Log Out");
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == 1) {
                    startActivity(new Intent(itemPage.this, Home.class));
                } else if (item.getItemId() == 2) {
                    startActivity(new Intent(itemPage.this, branchPage.class));
                } else if (item.getItemId() == 3) {
                    Intent i = new Intent(itemPage.this, MainActivity.class);
                    i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                }
                return true;
            });
            popup.show();
        });

        // Klik card item
        findViewById(R.id.card_iced_matcha).setOnClickListener(v ->
                startActivity(new Intent(itemPage.this, itemDetailIcedmatcha.class)));

        findViewById(R.id.card_hot_matcha).setOnClickListener(v ->
                startActivity(new Intent(itemPage.this, itemDetailHotmatcha.class)));

        findViewById(R.id.card_affogato).setOnClickListener(v ->
                startActivity(new Intent(itemPage.this, itemDetailMatchaaffogato.class)));

        findViewById(R.id.card_tiramisu).setOnClickListener(v ->
                startActivity(new Intent(itemPage.this, itemDetailMatchatiramisu.class)));

        findViewById(R.id.card_smoothie).setOnClickListener(v ->
                startActivity(new Intent(itemPage.this, itemDetailMatchasmoothie.class)));
    }
}