package oop.iub.g14pastryshop.nonuser;

public interface TaxCalculable {
    double VAT_RATE = 0.15; // 15% VAT
    double TAX_RATE = 0.05; // 5% Corporate Tax

    double calculateVAT();
    double calculateNetTax();
}
