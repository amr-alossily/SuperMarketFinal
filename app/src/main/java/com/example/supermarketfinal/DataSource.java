package com.example.supermarketfinal;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DataSource {

    public static List<Item> getItems() {
        List<Item> items = new ArrayList<>();
        items.add(new Item(1, "1001", "Matrix 330ml", 0.50, 0.08, 0, 100));
        items.add(new Item(2, "1002", "Milk", 10.50, 1.68, 0.50, 40));
        items.add(new Item(3, "1003", "Sugar", 3.50, 0.56, 1.25, 60));
        items.add(new Item(4, "1004", "Salt", 1.50, 0.24, 0, 80));
        items.add(new Item(5, "1005", "Candy", 4.50, 0.72, 0.50, 120));
        return items;
    }

    public static List<Transaction> getTransactions() {
        String now = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date());
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(1, now, 101, calculateNetTotal(1), calculateTax(1), calculateDiscount(1)));
        transactions.add(new Transaction(2, now, 102, calculateNetTotal(2), calculateTax(2), calculateDiscount(2)));
        transactions.add(new Transaction(3, now, 103, calculateNetTotal(3), calculateTax(3), calculateDiscount(3)));
        return transactions;
    }

    public static List<TransactionDetail> getDetails() {
        List<TransactionDetail> details = new ArrayList<>();
        details.add(new TransactionDetail(1, 1, 5, 0.40, 0.00));
        details.add(new TransactionDetail(1, 2, 2, 3.36, 1.00));
        details.add(new TransactionDetail(2, 3, 4, 2.24, 5.00));
        details.add(new TransactionDetail(3, 4, 2, 0.48, 0.00));
        return details;
    }

    public static String getItemName(int itemId) {
        for (Item item : getItems()) {
            if (item.getItemId() == itemId) {
                return item.getItemName();
            }
        }
        return "";
    }

    public static double getItemPrice(int itemId) {
        for (Item item : getItems()) {
            if (item.getItemId() == itemId) {
                return item.getPrice();
            }
        }
        return 0;
    }

    public static double calculateLineTotal(TransactionDetail detail) {
        double price = getItemPrice(detail.getItemId());
        return price * detail.getQty() + detail.getTax() - detail.getDiscount();
    }

    public static double calculateTax(int transId) {
        double totalTax = 0;
        for (TransactionDetail detail : getDetails()) {
            if (detail.getTransId() == transId) {
                totalTax += detail.getTax();
            }
        }
        return totalTax;
    }

    public static double calculateDiscount(int transId) {
        double totalDiscount = 0;
        for (TransactionDetail detail : getDetails()) {
            if (detail.getTransId() == transId) {
                totalDiscount += detail.getDiscount();
            }
        }
        return totalDiscount;
    }

    public static double calculateNetTotal(int transId) {
        double total = 0;
        for (TransactionDetail detail : getDetails()) {
            if (detail.getTransId() == transId) {
                total += calculateLineTotal(detail);
            }
        }
        return total;
    }
}