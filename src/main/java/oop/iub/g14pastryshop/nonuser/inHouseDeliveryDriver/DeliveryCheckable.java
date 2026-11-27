package oop.iub.g14pastryshop.nonuser.inHouseDeliveryDriver;

import java.io.Serializable;

public interface DeliveryCheckable extends Serializable {
    double deliveryFee = 60.0; //{final}
    boolean checkAddress();
    boolean checkItems();
    boolean checkDeliveryOTP(String otp);


}
