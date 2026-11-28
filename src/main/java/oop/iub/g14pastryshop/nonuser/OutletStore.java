package oop.iub.g14pastryshop.nonuser;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OutletStore implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String outletId;
    private String name;
    private String location;
    private final List<StockBatch> batches = new ArrayList<>();

    public OutletStore(String outletId, String name, String location) {
        this.outletId = outletId;
        this.name = name;
        this.location = location;
    }

    public String getOutletId() {
        return outletId;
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