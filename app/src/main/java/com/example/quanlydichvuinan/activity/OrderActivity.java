package com.example.quanlydichvuinan.activity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlydichvuinan.R;
import com.example.quanlydichvuinan.adapter.OrderAdapter;
import com.example.quanlydichvuinan.data.DataManager;
import com.example.quanlydichvuinan.model.Customer;
import com.example.quanlydichvuinan.model.Order;
import com.example.quanlydichvuinan.model.Service;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity {

    EditText edtMaDon, edtDienTich;

    Spinner spinnerCustomer, spinnerService;

    Button btnThemDon, btnBaoCao;

    RecyclerView recyclerOrder;

    OrderAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        anhXa();

        loadSpinner();

        adapter = new OrderAdapter(DataManager.orderList);

        recyclerOrder.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerOrder.setAdapter(adapter);

        btnThemDon.setOnClickListener(v -> themDon());

        btnBaoCao.setOnClickListener(v -> baoCao());
    }

    private void anhXa() {

        edtMaDon = findViewById(R.id.edtMaDon);

        edtDienTich = findViewById(R.id.edtDienTich);

        spinnerCustomer =
                findViewById(R.id.spinnerCustomer);

        spinnerService =
                findViewById(R.id.spinnerService);

        btnThemDon = findViewById(R.id.btnThemDon);

        btnBaoCao = findViewById(R.id.btnBaoCao);

        recyclerOrder = findViewById(R.id.recyclerOrder);
    }

    private void loadSpinner() {

        ArrayList<String> customerNames =
                new ArrayList<>();

        for (Customer c : DataManager.customerList) {

            customerNames.add(c.getTenKhachHang());
        }

        ArrayAdapter<String> customerAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        customerNames
                );

        customerAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerCustomer.setAdapter(customerAdapter);

        ArrayList<String> serviceNames =
                new ArrayList<>();

        for (Service s : DataManager.serviceList) {

            serviceNames.add(
                    s.getLoaiIn() + " - " + s.getKichThuoc()
            );
        }

        ArrayAdapter<String> serviceAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        serviceNames
                );

        serviceAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerService.setAdapter(serviceAdapter);
    }

    private void themDon() {

        String maDon =
                edtMaDon.getText().toString().trim();

        String dienTichText =
                edtDienTich.getText().toString().trim();

        if (maDon.isEmpty()
                || dienTichText.isEmpty()) {

            Toast.makeText(
                    this,
                    "Vui lòng nhập đầy đủ dữ liệu",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        double dienTich;

        try {

            dienTich =
                    Double.parseDouble(dienTichText);

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Diện tích không hợp lệ",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Customer customer =
                DataManager.customerList.get(
                        spinnerCustomer.getSelectedItemPosition()
                );

        Service service =
                DataManager.serviceList.get(
                        spinnerService.getSelectedItemPosition()
                );

        Order order =
                new Order(
                        maDon,
                        customer,
                        service,
                        dienTich
                );

        DataManager.orderList.add(order);

        adapter.notifyDataSetChanged();

        Toast.makeText(
                this,
                "Thêm đơn thành công",
                Toast.LENGTH_SHORT
        ).show();

        edtMaDon.setText("");

        edtDienTich.setText("");
    }

    private void baoCao() {

        ArrayList<Order> ketQua =
                new ArrayList<>();

        for (Order o : DataManager.orderList) {

            boolean dk1 =
                    o.getService()
                            .getKichThuoc()
                            .equalsIgnoreCase("A3");

            boolean dk2 =
                    o.getService()
                            .getLoaiIn()
                            .equalsIgnoreCase("Màu");

            boolean dk3 =
                    o.getThanhTien() > 500000;

            if (dk1 && dk2 && dk3) {

                ketQua.add(o);
            }
        }

        recyclerOrder.setAdapter(
                new OrderAdapter(ketQua)
        );

        Toast.makeText(
                this,
                "Tìm thấy: " + ketQua.size(),
                Toast.LENGTH_SHORT
        ).show();
    }
}