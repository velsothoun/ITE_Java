package com.example.demo.model;

public class Coffee {
    private String code;
    private String name;
    private double price;
    private boolean isAvailable;


    //default constructor
    public Coffee() {}


    //paramaterize constructor
    public Coffee(String code, String name, double price, boolean isAvailable){
        this.code = code;
        this.name = name;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    //getter setter

    public String getCode() { return code;}
    public void setCode(String code) { this.code = code;}

    public String getName() { return name;}
    public void setName(String name) { this.name = name;}

    public double getPrice() { return price;}
    public void setPrice(double price) { this.price = price;}

    public boolean isAvailable() { return isAvailable;}
    public void setAvailable(boolean isAvailable) {this.isAvailable = isAvailable;}
}
