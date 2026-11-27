package oop.iub.g14pastryshop.nonuser.inHouseDeliveryDriver;

import java.io.Serial;
import java.io.Serializable;

public class CustomerAddress implements Serializable {
    private String addressId; //{Primary}
    private String roadNo;
    private String areaNo;

    public CustomerAddress(String addressId, String roadNo, String areaNo) {
        this.addressId = addressId;
        this.roadNo = roadNo;
        this.areaNo = areaNo;
    }

    public boolean isValidAddress(){
        if(roadNo != null && !roadNo.isEmpty() && areaNo != null && !areaNo.isEmpty()){
            return true;
        } else{
            return false;
        }
    }
    public String getFullAddress(){
        return "Road: " + roadNo + ", Area: " + areaNo;
    }

    public String getAddressId() {
        return addressId;
    }

    public String getRoadNo() {
        return roadNo;
    }

    public String getAreaNo() {
        return areaNo;
    }
}
