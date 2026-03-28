package models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Bill {

    private String billId;
    private List<BillItem> items = new ArrayList<>();
    private double totalAmount = 0;
    private Date date;

    private static Integer counter = 0;

    public Bill() {
        this.billId=(++counter).toString();
        this.date=new Date();
    }

    public void addItem(String description, double amount) {
        items.add(new BillItem(description, amount));
        totalAmount += amount;
    }

    public void applyDiscount(String description, double amount) {
        items.add(new BillItem(description, -amount));
        totalAmount -= amount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public List<BillItem> getItems() {
        return items;
    }
}