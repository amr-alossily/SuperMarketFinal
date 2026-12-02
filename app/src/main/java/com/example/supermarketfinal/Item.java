package com.example.supermarketfinal;

public class Item {
    public Item(int itemId, String itemCode, String itemName, double price, double tax, double discount, int avaQty) {
        this.itemId = itemId;
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
        this.tax = tax;
        this.discount = discount;
        this.avaQty = avaQty;
    }

    private int itemId;
    private String itemCode;
    private String itemName;
    private double price;
    private double tax;
    private double discount;
    private int avaQty;

    public int getItemId() {
        return itemId;
    }

    public String getItemCode() {
        return itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public double getTax() {
        return tax;
    }

    public double getDiscount() {
        return discount;
    }

    public int getAvaQty() {
        return avaQty;
    }
}
