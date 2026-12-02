package com.example.supermarketfinal;

public class Transaction {
    private int transId;
    private String creationDate;
    private int empId;
    private double netTotal;
    private double tax;
    private double discount;

    public Transaction(int transId, String creationDate, int empId, double netTotal, double tax, double discount) {
        this.transId = transId;
        this.creationDate = creationDate;
        this.empId = empId;
        this.netTotal = netTotal;
        this.tax = tax;
        this.discount = discount;
    }

    public int getTransId() {
        return transId;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public int getEmpId() {
        return empId;
    }

    public double getNetTotal() {
        return netTotal;
    }

    public double getTax() {
        return tax;
    }

    public double getDiscount() {
        return discount;
    }
}
