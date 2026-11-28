package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MonthlyFinancialReport implements Serializable {
    private static final long serialVersionUID = 1L;

    private String reportId;   // {primary}
    private int month;
    private int year;
    private final ArrayList<WasteLossEntry> wasteLosses = new ArrayList<>();

    private double totalSales;
    private double totalExpenses;
    private double totalVat;
    private double totalTax;

    public MonthlyFinancialReport(String reportId, int month, int year) {
        this.reportId = reportId;
        this.month = month;
        this.year = year;
    }

    public void addWasteLoss(WasteLossEntry entry) {
        wasteLosses.add(entry);
    }

    /** Re-adds up this month's sales, expenses, VAT and tax from the full ledger. */
    public void compile(List<FinancialEntry> allEntries) {
        totalSales = 0;
        totalExpenses = 0;
        totalVat = 0;
        totalTax = 0;
        for (FinancialEntry e : allEntries) {
            if (e.getTransactionDate().getMonthValue() != month || e.getTransactionDate().getYear() != year) {
                continue;
            }
            if (e instanceof SalesLedgerEntry) {
                totalSales += e.getGrossAmount();
            } else if (e instanceof ExpenseRecord) {
                totalExpenses += e.getGrossAmount();
            }
            totalVat += e.calculateVAT();
            totalTax += e.calculateNetTax();
        }
    }

    public double getTotalWasteLoss() {
        double sum = 0;
        for (WasteLossEntry w : wasteLosses) sum += w.getLossAmount();
        return sum;
    }

    public double calculateNetProfit() {
        return totalSales - totalExpenses - getTotalWasteLoss();
    }

    public String getReportId() {
        return reportId;
    }
    public int getMonth() {
        return month;
    }
    public int getYear() {
        return year;
    }
    public List<WasteLossEntry> getWasteLosses() {
        return new ArrayList<>(wasteLosses);
    }
    public double getTotalSales() {
        return totalSales;
    }
    public double getTotalExpenses() {
        return totalExpenses;
    }
    public double getTotalVat() {
        return totalVat;
    }
    public double getTotalTax() { return
            totalTax;
    }
}
