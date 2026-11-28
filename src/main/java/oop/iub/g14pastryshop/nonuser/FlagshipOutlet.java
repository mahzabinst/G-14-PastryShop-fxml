package oop.iub.g14pastryshop.nonuser;

import java.time.LocalDate;

public class FlagshipOutlet extends OutletStore {
    private String flagshipRegId;
    private WastageReport wastageReport;

    /// zero parameter
    /// using superclass zero parameter constructor call at first
    public FlagshipOutlet(){
        super();

    }

    /// parameterized constructor
    public FlagshipOutlet(String storeId, String managerId, String cityZone, String paymentMethod, String totalRevenue, double wastageCost, LocalDate reportDate, boolean taxPaid, String flagshipRegId, WastageReport wastageReport) {
        ///OutletStore's parameterized constructor is called at first
        super(storeId, managerId, cityZone, paymentMethod, totalRevenue, wastageCost, reportDate, taxPaid);
        /// secondly the flagships own field are set as arguments
        this.flagshipRegId = flagshipRegId;
        this.wastageReport = wastageReport;
    }

    /// overriding the OutletStore abstract class method
    /// flagship :: NetProfit = TotalRevenue - WastageCost
    @Override
    public double calculateNetProfit(){
        //return this.totalRevenue - this.wastageCost; totalrevenue was string , diff datatype
        return this.totalRevenue - this.wastageCost;
    }

    /// overriding auditreport auditable abstract class

}
