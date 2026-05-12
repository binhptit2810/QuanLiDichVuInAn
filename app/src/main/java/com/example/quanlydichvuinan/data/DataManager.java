package com.example.quanlydichvuinan.data;

import com.example.quanlydichvuinan.model.Customer;
import com.example.quanlydichvuinan.model.Order;
import com.example.quanlydichvuinan.model.Service;

import java.util.ArrayList;

public class DataManager {

    public static ArrayList<Service> serviceList = new ArrayList<>();

    public static ArrayList<Customer> customerList = new ArrayList<>();

    public static ArrayList<Order> orderList = new ArrayList<>();

    static {

        serviceList.add(
                new Service(
                        "DV01",
                        "Màu",
                        "A3",
                        120000
                )
        );

        serviceList.add(
                new Service(
                        "DV02",
                        "Đen trắng",
                        "A4",
                        50000
                )
        );

        customerList.add(
                new Customer(
                        "KH01",
                        "Nguyễn Văn A",
                        "0123456789"
                )
        );

        customerList.add(
                new Customer(
                        "KH02",
                        "Trần Thị B",
                        "0987654321"
                )
        );

        orderList.add(
                new Order(
                        "OD01",
                        customerList.get(0),
                        serviceList.get(0),
                        5
                )
        );
    }
}