package com.example.ux_aol_chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Home extends AppCompatActivity {

    TextView welcomeText;
    ImageButton menuBtn;
    ImageView carouselImage;
    ImageButton prevBtn, nextBtn;

    int[] carouselImages = {
            R.drawable.hero_banner,
            R.drawable.matcha_latte,
            R.drawable.matcha_hot
    };
    int currentIndex = 0;
    Handler autoSlideHandler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        welcomeText = findViewById(R.id.textView2);
        menuBtn = findViewById(R.id.imageButton2);
        carouselImage = findViewById(R.id.imageView);
        prevBtn = findViewById(R.id.prevBtn);
        nextBtn = findViewById(R.id.nextBtn);

        // Ambil username dari Intent
        String username = getIntent().getStringExtra("username");
        if (username != null && !username.isEmpty()) {
            welcomeText.setText("Welcome, " + username);
        }

        // Carousel
        carouselImage.setImageResource(carouselImages[currentIndex]);

        prevBtn.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + carouselImages.length) % carouselImages.length;
            carouselImage.setImageResource(carouselImages[currentIndex]);
        });

        nextBtn.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % carouselImages.length;
            carouselImage.setImageResource(carouselImages[currentIndex]);
        });

        // Auto slide setiap 3 detik
        autoSlideHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                currentIndex = (currentIndex + 1) % carouselImages.length;
                carouselImage.setImageResource(carouselImages[currentIndex]);
                autoSlideHandler.postDelayed(this, 3000);
            }
        }, 3000);

        // Navigasi menu hamburger
        menuBtn.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(Home.this, menuBtn);
            popup.getMenu().add(0, 1, 0, "Our Menu");
            popup.getMenu().add(0, 2, 1, "Branch");
            popup.getMenu().add(0, 3, 2, "Log Out");
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == 1) {
                    startActivity(new Intent(Home.this, itemPage.class));
                } else if (item.getItemId() == 2) {
                    startActivity(new Intent(Home.this, branchPage.class));
                } else if (item.getItemId() == 3) {
                    Intent i = new Intent(Home.this, MainActivity.class);
                    i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                }
                return true;
            });
            popup.show();
        });

        // Tombol Our Menu & Our Stores
        findViewById(R.id.button2).setOnClickListener(v ->
                startActivity(new Intent(Home.this, itemPage.class)));
        findViewById(R.id.button4).setOnClickListener(v ->
                startActivity(new Intent(Home.this, branchPage.class)));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        autoSlideHandler.removeCallbacksAndMessages(null);
    }
}