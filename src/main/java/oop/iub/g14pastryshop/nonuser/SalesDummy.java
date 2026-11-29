package oop.iub.g14pastryshop.nonuser;

import oop.iub.g14pastryshop.nonuser.model.BranchSales;

import java.time.LocalDate;

public class SalesDummy
{
    public static BranchSales[] getSales() {
        return new BranchSales[]{
                new BranchSales("Dhanmondi", LocalDate.now(), 5000),
                new BranchSales("Dhanmondi", LocalDate.now(), 2500),
                new BranchSales("Gulshan", LocalDate.now(), 7000),
                new BranchSales("Gulshan", LocalDate.now().minusDays(1), 3500),
                new BranchSales("Uttara", LocalDate.now(), 4000),
                new BranchSales("Uttara", LocalDate.now().minusDays(1), 1500)
        };
    }
}