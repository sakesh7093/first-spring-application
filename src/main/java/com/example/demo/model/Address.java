package com.example.demo.model;

public class Address {
    public String Street;
    public String district;

    @Override
    public String toString() {
        return "Address{" +
                "Street='" + Street + '\'' +
                ", district='" + district + '\'' +
                '}';
    }
}
