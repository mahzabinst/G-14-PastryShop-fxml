package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

public abstract class FinancialEntry implements TaxCalculable {
    private String entryId;
    private String category;
    private double grossAmount;
    private LocalDate transactionDate;

    public FinancialEntry(String entryId, String category, double grossAmount, LocalDate transactionDate) {
        this.entryId = entryId;
        this.category = category;
        this.grossAmount = grossAmount;
        this.transactionDate = transactionDate;

    }

    public String getEntryId() {
        return entryId;
    }

    public String getCategory() {
        return category;
    }

    public double getGrossAmount() {
        return grossAmount;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;

    }
    @Override
    public String toString() {
        return "FinancialEntry{" +
                "entryId='" + entryId + '\'' +
                ", category='" + category + '\'' +
                ", grossAmount=" + grossAmount +
                ", transactionDate=" + transactionDate +
                '}';
}
    public double getVAT() { 

        return calculateVAT();
    }

    public double getNetFinancialImpact() { 

        return calculateNetFinancialImpact();
    }

    public abstract double calculateVAT();

    public abstract double calculateNetTax();

    public abstract double calculateNetFinancialImpact();
}
