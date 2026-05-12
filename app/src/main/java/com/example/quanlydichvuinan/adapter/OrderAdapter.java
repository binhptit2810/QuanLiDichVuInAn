package com.example.quanlydichvuinan.adapter;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlydichvuinan.R;
import com.example.quanlydichvuinan.data.DataManager;
import com.example.quanlydichvuinan.model.Customer;
import com.example.quanlydichvuinan.model.Order;
import com.example.quanlydichvuinan.model.Service;

import java.util.ArrayList;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {

    private ArrayList<Order> list;

    public OrderAdapter(ArrayList<Order> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {

        Order o = list.get(position);

        String text =
                "Mã đơn: " + o.getMaDon()
                        + "\nKhách hàng: "
                        + o.getCustomer().getTenKhachHang()
                        + "\nLoại in: "
                        + o.getService().getLoaiIn()
                        + "\nKích thước: "
                        + o.getService().getKichThuoc()
                        + "\nThành tiền: "
                        + o.getThanhTien();

        holder.txtOrder.setText(text);

        // XÓA
        holder.btnXoaOrder.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(v.getContext());

            builder.setTitle("Xóa");

            builder.setMessage(
                    "Bạn có chắc muốn xóa?"
            );

            builder.setPositiveButton("Có",
                    (dialog, which) -> {

                        list.remove(position);

                        notifyDataSetChanged();
                    });

            builder.setNegativeButton("Không", null);

            builder.show();
        });

        // SỬA
        holder.btnSuaOrder.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(v.getContext());

            builder.setTitle("Sửa đơn in");

            View view = LayoutInflater
                    .from(v.getContext())
                    .inflate(
                            R.layout.dialog_update_order,
                            null
                    );

            Spinner spinnerCustomer =
                    view.findViewById(
                            R.id.spinnerSuaCustomer
                    );

            Spinner spinnerService =
                    view.findViewById(
                            R.id.spinnerSuaService
                    );

            EditText edtDienTich =
                    view.findViewById(
                            R.id.edtSuaDienTich
                    );

            ArrayList<String> customerNames =
                    new ArrayList<>();

            for (Customer c :
                    DataManager.customerList) {

                customerNames.add(
                        c.getTenKhachHang()
                );
            }

            ArrayAdapter<String> customerAdapter =
                    new ArrayAdapter<>(
                            v.getContext(),
                            android.R.layout.simple_spinner_item,
                            customerNames
                    );

            customerAdapter.setDropDownViewResource(
                    android.R.layout
                            .simple_spinner_dropdown_item
            );

            spinnerCustomer.setAdapter(customerAdapter);

            ArrayList<String> serviceNames =
                    new ArrayList<>();

            for (Service s :
                    DataManager.serviceList) {

                serviceNames.add(
                        s.getLoaiIn()
                                + " - "
                                + s.getKichThuoc()
                );
            }

            ArrayAdapter<String> serviceAdapter =
                    new ArrayAdapter<>(
                            v.getContext(),
                            android.R.layout.simple_spinner_item,
                            serviceNames
                    );

            serviceAdapter.setDropDownViewResource(
                    android.R.layout
                            .simple_spinner_dropdown_item
            );

            spinnerService.setAdapter(serviceAdapter);

            edtDienTich.setText(
                    String.valueOf(o.getDienTich())
            );

            builder.setView(view);

            builder.setPositiveButton("Lưu",
                    (dialog, which) -> {

                        Customer customer =
                                DataManager.customerList.get(
                                        spinnerCustomer
                                                .getSelectedItemPosition()
                                );

                        Service service =
                                DataManager.serviceList.get(
                                        spinnerService
                                                .getSelectedItemPosition()
                                );

                        double dienTich =
                                Double.parseDouble(
                                        edtDienTich
                                                .getText()
                                                .toString()
                                );

                        o.setCustomer(customer);

                        o.setService(service);

                        o.setDienTich(dienTich);

                        notifyDataSetChanged();
                    });

            builder.setNegativeButton("Hủy", null);

            builder.show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtOrder;

        Button btnSuaOrder, btnXoaOrder;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtOrder =
                    itemView.findViewById(R.id.txtOrder);

            btnSuaOrder =
                    itemView.findViewById(
                            R.id.btnSuaOrder
                    );

            btnXoaOrder =
                    itemView.findViewById(
                            R.id.btnXoaOrder
                    );
        }
    }
}