package com.example.ux_aol_chimatcha;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class itemDetailMatchaaffogato extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_detail_matchaaffogato);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupSpinners();
        setupPlaceOrder();

        findViewById(R.id.backBtn).setOnClickListener(v -> finish());
    }

    private void setupSpinners() {
        String[] iceOptions = {"Select", "No Ice", "Less Ice", "Normal Ice", "Extra Ice"};
        String[] sweetOptions = {"Select", "Less Sweet", "Normal", "Extra Sweet"};

        Spinner iceSpinner = findViewById(R.id.spinner);
        Spinner sweetSpinner = findViewById(R.id.spinner2);

        iceSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, iceOptions));
        sweetSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sweetOptions));
    }

    private void setupPlaceOrder() {
        Button placeOrderBtn = findViewById(R.id.button);
        EditText quantityEt = findViewById(R.id.editTextTextQuantity);

        placeOrderBtn.setOnClickListener(v -> {
            String quantity = quantityEt.getText().toString().trim();

            if (quantity.isEmpty() || quantity.equals("0")) {
                new MaterialAlertDialogBuilder(this)
                        .setTitle("Invalid Quantity")
                        .setMessage("Please enter a valid quantity.")
                        .setPositiveButton("OK", null)
                        .show();
            } else {
                new MaterialAlertDialogBuilder(this)
                        .setTitle("Order Placed!")
                        .setMessage("Your order has been placed. Confirmation will be sent to your email.")
                        .setPositiveButton("OK", (dialog, which) -> {
                            startActivity(new Intent(this, itemPage.class));
                            finish();
                        })
                        .show();
            }
        });
    }
}