package com.example.quanlydichvuinan.model;

public class Order {

    private String maDon;
    private Customer customer;
    private Service service;
    private double dienTich;
    private double thanhTien;

    public Order() {
    }

    public Order(String maDon, Customer customer, Service service, double dienTich) {
        this.maDon = maDon;
        this.customer = customer;
        this.service = service;
        this.dienTich = dienTich;
        this.thanhTien = dienTich * service.getGiaMoiM2();
    }

    public String getMaDon() {
        return maDon;
    }

    public void setMaDon(String maDon) {
        this.maDon = maDon;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    public double getDienTich() {
        return dienTich;
    }

    public void setDienTich(double dienTich) {
        this.dienTich = dienTich;
        this.thanhTien = dienTich * service.getGiaMoiM2();
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }

}