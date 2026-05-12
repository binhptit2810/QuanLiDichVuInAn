package com.example.quanlydichvuinan.model;

public class Service {

    private String maDichVu;
    private String loaiIn;
    private String kichThuoc;
    private double giaMoiM2;

    public Service() {
    }

    public Service(String maDichVu, String loaiIn, String kichThuoc, double giaMoiM2) {
        this.maDichVu = maDichVu;
        this.loaiIn = loaiIn;
        this.kichThuoc = kichThuoc;
        this.giaMoiM2 = giaMoiM2;
    }

    public String getMaDichVu() {
        return maDichVu;
    }

    public void setMaDichVu(String maDichVu) {
        this.maDichVu = maDichVu;
    }

    public String getLoaiIn() {
        return loaiIn;
    }

    public void setLoaiIn(String loaiIn) {
        this.loaiIn = loaiIn;
    }

    public String getKichThuoc() {
        return kichThuoc;
    }

    public void setKichThuoc(String kichThuoc) {
        this.kichThuoc = kichThuoc;
    }

    public double getGiaMoiM2() {
        return giaMoiM2;
    }

    public void setGiaMoiM2(double giaMoiM2) {
        this.giaMoiM2 = giaMoiM2;
    }

    @Override
    public String toString() {
        return maDichVu + " - " + loaiIn;
    }
}