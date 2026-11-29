package oop.iub.g14pastryshop.user;

import oop.iub.g14pastryshop.nonuser.OutletStore;

import java.io.Serializable;
import java.util.ArrayList;

public abstract class CEO extends User implements Serializable {

    private String ceoID; // {primary for ceo }

///  to keep the Flagship and standardOutlet in a same Arraylist
    private ArrayList<OutletStore> outletList; // also req for Aggregation


/// zero constructor with outletList
    public CEO() {
        super();

        /// so that it don't pull any NULLPointerException
        this.outletList = new ArrayList<>();
    }

    /// parameterized constructor without outletList
    public CEO(String userId, String username, String name, String email, String password, String role) {
        super(userId, username, name, email, password, role);
        this.ceoID = userId;
        this.outletList = new ArrayList<OutletStore>();
    }
/// the public method
    ///  the helper method that adds the flagship and standard outlet list
    public void addOutletStore(OutletStore outlet){
        if (outlet!=null){
            this.outletList.add(outlet);
        }
    }

    /// all getters
    public String getCeoID() {
        return ceoID;
    }

    public ArrayList<OutletStore> getOutletList() {
        return outletList;
    }


    ///  valid setters
    // for encapsulation arraylist should be kept at setters

    /// all tostrings
    @Override
    public String toString() {
        return "CEO{" +
                "ceoID='" + ceoID + '\'' +
                ", outletList=" + outletList +
                '}';
    }
}
