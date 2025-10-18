package com.example.kt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CheckoutActivity extends AppCompatActivity {
        TextView tvSummary; Button btnBack, btnConfirm;
    String name; int qty; double price, vat, discount;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        tvSummary = findViewById(R.id.tvSummary);
            btnBack = findViewById(R.id.btnBack);
        btnConfirm = findViewById(R.id.btnConfirm);

        Intent it = getIntent();
        name = it.getStringExtra("name");
        qty = it.getIntExtra("qty", 0);
        price = it.getDoubleExtra("price", 0);
        vat = it.getDoubleExtra("vat", 0);
        discount = it.getDoubleExtra("discount", 0);
        double subtotal = qty * price;
        double vatAmt = subtotal * vat / 100.0;
        double discAmt = subtotal * discount / 100.0;
        double total = subtotal + vatAmt - discAmt;
        tvSummary.setText(
                "Tên hàng: " + name +
                        "\nSL x ĐG: " + qty + " x " + String.format("%,.0f", price) +
                        "\nTạm tính: " + String.format("%,.0f", subtotal) +
                        "\nVAT (" + vat + "%): " + String.format("%,.0f", vatAmt) +
                        "\nGiảm giá (" + discount + "%): -" + String.format("%,.0f", discAmt) +
                        "\n------------------------------" +
                        "\nTỔNG: " + String.format("%,.0f VND", total)
        );
        btnBack.setOnClickListener(v -> finish());
        btnConfirm.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra("total", total);
            setResult(RESULT_OK, data);
            finish();
        });
    }
}
