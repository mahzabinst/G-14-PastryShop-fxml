package oop.iub.g14pastryshop.nonuser;

import oop.iub.g14pastryshop.branchManager.model.DeliveryAssignment;

import java.time.LocalDate;

public class OrderlistDummy
{
    public static DeliveryAssignment[] getOrders() {
        DeliveryAssignment o1 = new DeliveryAssignment("A001", "B01", "Dhanmondi", LocalDate.now(),
                "O101", "Rahim", "House 5, Road 3, Dhanmondi", "Cash", "", "", "TRK001");
        DeliveryAssignment o2 = new DeliveryAssignment("A002", "B01", "Dhanmondi", LocalDate.now().minusDays(1),
                "O102", "Nabila", "House 12, Road 7, Gulshan", "Card", "", "", "TRK002");
        DeliveryAssignment o3 = new DeliveryAssignment("A003", "B01", "Dhanmondi", LocalDate.now().minusDays(2),
                "O103", "Tanvir", "Flat 4B, Banani", "bKash", "", "", "TRK003");
        DeliveryAssignment o4 = new DeliveryAssignment("A004", "B01", "Dhanmondi", LocalDate.now(),
                "O104", "Sadia", "House 9, Uttara Sector 4", "Cash", "", "", "TRK004");

        return new DeliveryAssignment[]{o1, o2, o3, o4};
    }
}