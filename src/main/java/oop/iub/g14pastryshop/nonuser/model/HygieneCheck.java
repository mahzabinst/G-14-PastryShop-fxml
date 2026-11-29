package oop.iub.g14pastryshop.nonuser.model;

import java.io.Serializable;

public class HygieneCheck implements Serializable {
    private String checkId; //{Primary}
    private double hygieneScore;
    private String remarks;


    public HygieneCheck(String checkId, double hygieneScore, String remarks) {
        this.checkId = checkId;
        this.hygieneScore = hygieneScore;
        this.remarks = remarks;
    }

    public String getCheckId() {
        return checkId;
    }

    public double getHygieneScore() {
        return hygieneScore;
    }

    public String getRemarks() {
        return remarks;
    }
}
