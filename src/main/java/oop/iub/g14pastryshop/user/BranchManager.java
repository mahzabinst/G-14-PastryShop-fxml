package oop.iub.g14pastryshop.user;

import java.io.Serializable;

public class BranchManager extends User implements Serializable {
    private String branchManagerID; //{Primary}
    private String branchId; // {Foreign}

    //NEDED FOR USING USER ZERO CONTRUCTOR 

    public BranchManager() {
    super();
    }

    public BranchManager(String branchManagerID, String branchId) {
        this.branchManagerID = branchManagerID;
        this.branchId = branchId;
    }

    public String getBranchManagerID() {
        return branchManagerID;
    }

    public void setBranchManagerID(String branchManagerID) {
        this.branchManagerID = branchManagerID;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }
}
