package oop.iub.g14pastryshop.nonuser;

import oop.iub.g14pastryshop.branchManager.model.BranchActivity;
import oop.iub.g14pastryshop.branchManager.model.DeliveryAssignment;
import oop.iub.g14pastryshop.nonuser.branchManager.EmployeeShift;

import java.time.LocalDate;

public class ActivityDummy
{
    public static BranchActivity[] getActivities() {
        return new BranchActivity[]{
                new EmployeeShift("S001", "B01", "Dhanmondi", LocalDate.now(), "E01", "Rafi", 8, 150),
                new DeliveryAssignment("D001", "B01", "Dhanmondi", LocalDate.now(),
                        "O101", "Rahim", "House 5, Dhanmondi", "Cash", "", "Karim", "TRK001"),
                new EmployeeShift("S002", "B02", "Gulshan", LocalDate.now(), "E02", "Nila", 6, 200),
                new DeliveryAssignment("D002", "B02", "Gulshan", LocalDate.now().minusDays(1),
                        "O102", "Nabila", "House 12, Gulshan", "Card", "", "Salam", "TRK002"),
                new EmployeeShift("S003", "B03", "Uttara", LocalDate.now(), "E03", "Tamim", 8, 120),
                new EmployeeShift("S004", "B03", "Uttara", LocalDate.now().minusDays(1), "E04", "Sima", 5, 130)
        };
    }
}