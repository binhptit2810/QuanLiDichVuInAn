package com.example.quanlydichvuinan.adapter;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlydichvuinan.R;
import com.example.quanlydichvuinan.model.Service;

import java.util.ArrayList;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ViewHolder> {

    private ArrayList<Service> list;

    public ServiceAdapter(ArrayList<Service> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Service s = list.get(position);

        String text =
                "Mã: " + s.getMaDichVu()
                        + "\nLoại: " + s.getLoaiIn()
                        + "\nKích thước: " + s.getKichThuoc()
                        + "\nGiá: " + s.getGiaMoiM2();

        holder.txtService.setText(text);

        // XÓA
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

        // SỬA
        holder.btnSua.setOnClickListener(v -> {

            AlertDialog.Builder builder =
                    new AlertDialog.Builder(v.getContext());

            builder.setTitle("Sửa dịch vụ");

            View view = LayoutInflater.from(v.getContext())
                    .inflate(R.layout.dialog_update_service, null);

            EditText edtLoai =
                    view.findViewById(R.id.edtSuaLoai);

            EditText edtKichThuoc =
                    view.findViewById(R.id.edtSuaKichThuoc);

            EditText edtGia =
                    view.findViewById(R.id.edtSuaGia);

            edtLoai.setText(s.getLoaiIn());

            edtKichThuoc.setText(s.getKichThuoc());

            edtGia.setText(String.valueOf(s.getGiaMoiM2()));

            builder.setView(view);

            builder.setPositiveButton("Lưu",
                    (dialog, which) -> {

                        String loai =
                                edtLoai.getText().toString();

                        String kichThuoc =
                                edtKichThuoc.getText().toString();

                        String giaText =
                                edtGia.getText().toString();

                        if (loai.isEmpty()
                                || kichThuoc.isEmpty()
                                || giaText.isEmpty()) {

                            return;
                        }

                        double gia =
                                Double.parseDouble(giaText);

                        s.setLoaiIn(loai);

                        s.setKichThuoc(kichThuoc);

                        s.setGiaMoiM2(gia);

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

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtService;

        Button btnSua, btnXoa;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtService =
                    itemView.findViewById(R.id.txtService);

            btnSua =
                    itemView.findViewById(R.id.btnSua);

            btnXoa =
                    itemView.findViewById(R.id.btnXoa);
        }
    }
}