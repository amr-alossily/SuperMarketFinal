package com.example.supermarketfinal;

public class TransactionDetail {
    private int transId;
    private int itemId;
    private int qty;
    private double tax;
    private double discount;

    public TransactionDetail(int transId, int itemId, int qty, double tax, double discount) {
        this.transId = transId;
        this.itemId = itemId;
        this.qty = qty;
        this.tax = tax;
        this.discount = discount;
    }

    public int getTransId() {
        return transId;
    }

    public int getItemId() {
        return itemId;
    }

    public int getQty() {
        return qty;
    }

    public double getTax() {
        return tax;
    }

    public double getDiscount() {
        return discount;
    }
}
