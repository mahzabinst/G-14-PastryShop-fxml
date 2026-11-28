package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

public class StandardOutlet extends OutletStore {
    private double deliveryCommission;

/// zero parameter
    public StandardOutlet() {
        super();
    }
//// parameterized
    public StandardOutlet(String storeId, String managerId, String cityZone, String paymentMethod, double totalRevenue, double wastageCost, LocalDate reportDate, boolean taxPaid, double deliveryCommission) {
        super(storeId, managerId, cityZone, paymentMethod, totalRevenue, wastageCost, reportDate, taxPaid);
        this.deliveryCommission = deliveryCommission;
    }


    /// all getters
    public double getDeliveryCommission() {
        return deliveryCommission;
    }

    /// valid setters
    //delivery commission actually varies from platform another platform
    /// if placing dcommission as "final field" have to face problem in constructor, there is zero parameter present

    public void setDeliveryCommission(double deliveryCommission) {
        this.deliveryCommission = deliveryCommission;
    }

    /// all to strings
    @Override
    public String toString() {
        return "StandardOutlet{" +
                "deliveryCommission=" + deliveryCommission +
                '}';
    }
    /// overriding the calculateNetProfit inherited from OutletStore
    @Override
    public  double calculateNetProfit(){
        return (this.totalRevenue - this.wastageCost)-(this.totalRevenue * (this.deliveryCommission/100)); //take input as 15% or 18%

    }

    /// overriding getAuditReport from Auditable interface
    @Override public String getAuditReport() {
        return "Store Id='" + this.storeId + '\'' +
                ", Outlet Type='Standard'" +
                ", Delivery Commission=" + this.deliveryCommission + '%'+
                ", Net Profit=TAKA" + this.calculateNetProfit() +
                ", Tax Paid=" + this.isTaxPaid();
    }

}
