package com.example.quanlydichvuinan.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlydichvuinan.R;
import com.example.quanlydichvuinan.adapter.ServiceAdapter;
import com.example.quanlydichvuinan.data.DataManager;
import com.example.quanlydichvuinan.model.Service;

public class ServiceActivity extends AppCompatActivity {

    EditText edtMa, edtLoai, edtKichThuoc, edtGia;
    Button btnThem;
    RecyclerView recyclerService;

    ServiceAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service);

        anhXa();

        adapter = new ServiceAdapter(DataManager.serviceList);

        recyclerService.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerService.setAdapter(adapter);

        btnThem.setOnClickListener(v -> themDichVu());
    }

    private void anhXa() {

        edtMa = findViewById(R.id.edtMa);
        edtLoai = findViewById(R.id.edtLoai);
        edtKichThuoc = findViewById(R.id.edtKichThuoc);
        edtGia = findViewById(R.id.edtGia);

        btnThem = findViewById(R.id.btnThem);

        recyclerService = findViewById(R.id.recyclerService);
    }

    private void themDichVu() {

        String ma = edtMa.getText().toString().trim();
        String loai = edtLoai.getText().toString().trim();
        String kichThuoc = edtKichThuoc.getText().toString().trim();
        String giaText = edtGia.getText().toString().trim();

        if (ma.isEmpty()
                || loai.isEmpty()
                || kichThuoc.isEmpty()
                || giaText.isEmpty()) {

            Toast.makeText(
                    this,
                    "Vui lòng nhập đầy đủ dữ liệu",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        double gia;

        try {

            gia = Double.parseDouble(giaText);

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Giá không hợp lệ",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Service service =
                new Service(ma, loai, kichThuoc, gia);

        DataManager.serviceList.add(service);

        adapter.notifyDataSetChanged();

        Toast.makeText(
                this,
                "Thêm dịch vụ thành công",
                Toast.LENGTH_SHORT
        ).show();

        edtMa.setText("");
        edtLoai.setText("");
        edtKichThuoc.setText("");
        edtGia.setText("");
    }
}