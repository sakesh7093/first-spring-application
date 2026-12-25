package com.example.demo.model;

public class Employe {
    public int id;
    public String name;
    public String Email;
    public Address address;

    @Override
    public String toString() {
        return "Employe{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", Email='" + Email + '\'' +
                ", address=" + address +
                '}';
    }
}
