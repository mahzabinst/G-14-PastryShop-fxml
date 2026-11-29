package oop.iub.g14pastryshop.nonuser;
// for proper method overloading , utility class
public class FinancialAuditor {


    /// zero constructor
    public FinancialAuditor() {}

    /// Overloaded 1: basic Audit
    public double audit(double totalRevenue , double wastageCost){
        return totalRevenue - wastageCost;
    }


    /// overloaded 2: Audit with delivery commission deduction
    public double audit(double totalRevenue, double wastageCost, double deliveryCommission){
        return (totalRevenue - wastageCost)-(totalRevenue * (deliveryCommission/100));

    }

    /// overloaded 3 : Audit with Commission and taxRate
    /// taxRate direct parameter , input take as 15% , not 0.15
    public double audit(double totalRevenue, double wastageCost, double deliveryCommission, double taxRate    ){
        double netStd= (totalRevenue - wastageCost)-(totalRevenue * (deliveryCommission/100));
        return netStd-(netStd*(taxRate/100));

    }
}
