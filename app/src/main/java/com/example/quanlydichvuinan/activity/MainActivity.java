package com.example.quanlydichvuinan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.quanlydichvuinan.R;

public class MainActivity extends AppCompatActivity {

    Button btnService, btnCustomer, btnOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnService = findViewById(R.id.btnService);
        btnCustomer = findViewById(R.id.btnCustomer);
        btnOrder = findViewById(R.id.btnOrder);

        btnService.setOnClickListener(v -> {
            startActivity(new Intent(this, ServiceActivity.class));
        });

        btnCustomer.setOnClickListener(v -> {
            startActivity(new Intent(this, CustomerActivity.class));
        });

        btnOrder.setOnClickListener(v -> {
            startActivity(new Intent(this, OrderActivity.class));
        });
    }

}