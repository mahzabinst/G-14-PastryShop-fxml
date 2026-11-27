package oop.iub.g14pastryshop.nonuser.branchManager;

import java.io.Serializable;

public interface  HygieneCheckable extends Serializable {
    double minPassScore = 80.0; //{final}
    double getHygieneScore();
    boolean isHygienePassed();
}
