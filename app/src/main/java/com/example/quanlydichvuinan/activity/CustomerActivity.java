package com.example.quanlydichvuinan.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlydichvuinan.R;
import com.example.quanlydichvuinan.adapter.CustomerAdapter;
import com.example.quanlydichvuinan.data.DataManager;
import com.example.quanlydichvuinan.model.Customer;

public class CustomerActivity extends AppCompatActivity {

    EditText edtMaKH, edtTenKH, edtSDT;
    Button btnThemKH;
    RecyclerView recyclerCustomer;

    CustomerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer);

        anhXa();

        adapter = new CustomerAdapter(DataManager.customerList);

        recyclerCustomer.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerCustomer.setAdapter(adapter);

        btnThemKH.setOnClickListener(v -> themKhachHang());
    }

    private void anhXa() {

        edtMaKH = findViewById(R.id.edtMaKH);
        edtTenKH = findViewById(R.id.edtTenKH);
        edtSDT = findViewById(R.id.edtSDT);

        btnThemKH = findViewById(R.id.btnThemKH);

        recyclerCustomer = findViewById(R.id.recyclerCustomer);
    }

    private void themKhachHang() {

        String ma = edtMaKH.getText().toString().trim();
        String ten = edtTenKH.getText().toString().trim();
        String sdt = edtSDT.getText().toString().trim();

        if (ma.isEmpty()
                || ten.isEmpty()
                || sdt.isEmpty()) {

            Toast.makeText(
                    this,
                    "Vui lòng nhập đầy đủ dữ liệu",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Customer customer =
                new Customer(ma, ten, sdt);

        DataManager.customerList.add(customer);

        adapter.notifyDataSetChanged();

        Toast.makeText(
                this,
                "Thêm khách hàng thành công",
                Toast.LENGTH_SHORT
        ).show();

        edtMaKH.setText("");
        edtTenKH.setText("");
        edtSDT.setText("");
    }
}