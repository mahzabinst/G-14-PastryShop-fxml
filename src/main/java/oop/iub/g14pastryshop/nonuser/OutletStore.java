package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OutletStore implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String outletID;
    private String name;
    private String location;
    private final List<StockBatch> batches = new ArrayList<>();

    public OutletStore(String outletID, String name, String location) {
        this.outletID = outletID;
        this.name = name;
        this.location = location;
    }

    public String getOutletID() { // CHANGED: Standardized camelCase naming (outletID) while keeping getOutletId() below
        return outletID;
    }

    public String getOutletId() {
        return outletID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<StockBatch> getBatches() {
        return batches;
    }

    public void addBatch(StockBatch batch) {
        if (batch != null) {
            batches.add(batch);
        }
    }
}