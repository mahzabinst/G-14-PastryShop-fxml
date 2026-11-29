package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;

public interface Approvable extends Serializable {
    boolean approveBudget(double maxAllowed);
    double calculateTax();
}