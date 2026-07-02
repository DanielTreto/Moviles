package com.example.examenmoviles_daniel.Models;

import com.example.examenmoviles_daniel.App.MyApp;

import io.realm.RealmObject;
import io.realm.annotations.PrimaryKey;

public class Item extends RealmObject {

    @PrimaryKey
    private int id;
    private String name;
    private String category;
    private double price;
    private int quantity;
    private boolean purchased;

    public Item() {

    }

    public Item(String name, String category, double price, int quantity, boolean purchased) {
        this.id = MyApp.itemId.incrementAndGet();
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.purchased = purchased;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isPurchased() {
        return purchased;
    }

    public void setPurchased(boolean purchased) {
        this.purchased = purchased;
    }
}
