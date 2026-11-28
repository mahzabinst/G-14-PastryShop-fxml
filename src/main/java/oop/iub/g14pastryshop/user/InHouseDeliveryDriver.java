package oop.iub.g14pastryshop.user;

public class InHouseDeliveryDriver extends User{
    private String inHouseDeliveryDriverId; //{Primary}
    private String branchId; //{Foreign}


    public InHouseDeliveryDriver(String inHouseDeliveryDriverId, String branchId) {
        this.inHouseDeliveryDriverId = inHouseDeliveryDriverId;
        this.branchId = branchId;
    }
}
