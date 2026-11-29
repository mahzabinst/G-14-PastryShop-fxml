package oop.iub.g14pastryshop.nonuser.model;

import java.io.Serializable;
import java.time.LocalDate;

public class BranchSales implements Serializable {
    private String branchName;
    private LocalDate saleDate;
    private double amount;

    public BranchSales(String branchName, LocalDate saleDate, double amount) {
        this.branchName = branchName;
        this.saleDate = saleDate;
        this.amount = amount;
    }

    public String getBranchName() { return branchName; }
    public LocalDate getSaleDate() { return saleDate; }
    public double getAmount() { return amount; }
}