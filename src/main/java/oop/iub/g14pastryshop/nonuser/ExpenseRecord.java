package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

public class ExpenseRecord extends FinancialEntry{
    private static final double EXPENSE_VAT_RATE = 0.05;

    private String receiptNumber;   // {unique}
    private String expenseType;

    public ExpenseRecord(String entryId, String category, double grossAmount, LocalDate transactionDate, String receiptNumber, String expenseType) {
        super(entryId, category, grossAmount, transactionDate);
        this.receiptNumber = receiptNumber;
        this.expenseType = expenseType;
    }

    public String getReceiptNumber() {
        return receiptNumber;
    }

    public String getExpenseType() {

        return expenseType;
    }
    @Override
    public double calculateVAT() {
        return getGrossAmount() * EXPENSE_VAT_RATE;
    }

    @Override
    public double calculateNetTax() {
        return 0.0;
    }

    @Override
    public double calculateNetFinancialImpact() {
        return -1.0 * getGrossAmount(); }
}
