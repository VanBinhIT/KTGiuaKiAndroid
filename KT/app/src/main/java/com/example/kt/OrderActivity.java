package com.example.kt;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {
    EditText etName, etQty, etPrice, etVat, etDiscount;
    TextView tvResult; Button btnNext;

    private final ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), r -> {
                if (r.getResultCode() == RESULT_OK && r.getData() != null) {
                    double total = r.getData().getDoubleExtra("total", -1);
                    if (total >= 0) tvResult.setText("Tổng thanh toán: " + String.format("%,.0f VND", total));
                }
            });
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        etName = findViewById(R.id.etName);
        etQty = findViewById(R.id.etQty);
        etPrice = findViewById(R.id.etPrice);
        etVat = findViewById(R.id.etVat);
        etDiscount = findViewById(R.id.etDiscount);
        tvResult = findViewById(R.id.tvResult);
        btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            if (TextUtils.isEmpty(etName.getText()) ||
                    TextUtils.isEmpty(etQty.getText()) ||
                    TextUtils.isEmpty(etPrice.getText())) {
                Toast.makeText(this, "Nhập Tên hàng, Số lượng, Đơn giá", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent i = new Intent(this, CheckoutActivity.class);
            i.putExtra("name", etName.getText().toString().trim());
            i.putExtra("qty", Integer.parseInt(etQty.getText().toString().trim()));
                i.putExtra("price", parse(etPrice.getText().toString()));
            i.putExtra("vat", parse(etVat.getText().toString()));          // %
            i.putExtra("discount", parse(etDiscount.getText().toString())); // %
                launcher.launch(i);
        });
    }

    private double parse(String s) { try { return Double.parseDouble(s.trim()); } catch (Exception e) { return 0; } }
}