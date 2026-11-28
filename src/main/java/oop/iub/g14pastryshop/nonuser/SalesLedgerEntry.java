package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

import static oop.iub.g14pastryshop.nonuser.TaxCalculable.TAX_RATE;
import static oop.iub.g14pastryshop.nonuser.TaxCalculable.VAT_RATE;

public class SalesLedgerEntry extends FinancialEntry {

    private String invoiceReference;   // {foreign}
    private String paymentMode;        // Cash, Card, MFS

    public SalesLedgerEntry(String entryId, String category, double grossAmount,LocalDate transactionDate, String invoiceReference, String paymentMode) {
        super(entryId, category, grossAmount, transactionDate);
        this.invoiceReference = invoiceReference;
        this.paymentMode = paymentMode;
}
    public String getInvoiceReference() {
        return invoiceReference;
    }
    public String getPaymentMode() {

        return paymentMode;
    }


    @Override
    public double calculateVAT() {

        return getGrossAmount() * VAT_RATE;
    }

    @Override
    public double calculateNetTax() {

        return getGrossAmount() * TAX_RATE;
    }

    @Override
    public double calculateNetFinancialImpact() {

        return getGrossAmount() - calculateVAT() - calculateNetTax();
    }
}
