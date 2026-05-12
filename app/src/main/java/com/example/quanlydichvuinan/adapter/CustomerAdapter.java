package com.example.quanlydichvuinan.adapter;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlydichvuinan.R;
import com.example.quanlydichvuinan.model.Customer;

import java.util.ArrayList;

public class CustomerAdapter extends RecyclerView.Adapter<CustomerAdapter.ViewHolder> {

    private ArrayList<Customer> list;

    public CustomerAdapter(ArrayList<Customer> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_customer, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Customer c = list.get(position);

        String text =
                "Mã KH: " + c.getMaKhachHang()
                        + "\nTên: " + c.getTenKhachHang()
                        + "\nSĐT: " + c.getSoDienThoai();

        holder.txtCustomer.setText(text);

        holder.btnXoa.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(v.getContext());

            builder.setTitle("Xóa");
            builder.setMessage("Bạn có chắc muốn xóa?");

            builder.setPositiveButton("Có", (dialog, which) -> {

                list.remove(position);

                notifyDataSetChanged();
            });

            builder.setNegativeButton("Không", null);

            builder.show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtCustomer;
        Button btnXoa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtCustomer = itemView.findViewById(R.id.txtCustomer);

            btnXoa = itemView.findViewById(R.id.btnXoaCustomer);
        }
    }
}