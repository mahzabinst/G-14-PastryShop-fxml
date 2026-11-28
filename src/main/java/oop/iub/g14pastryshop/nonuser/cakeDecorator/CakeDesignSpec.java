package oop.iub.g14pastryshop.nonuser.cakeDecorator;

import java.io.Serializable;

public class CakeDesignSpec implements Serializable {
    private double sizeInLbs;
    private String flavour;
    private int layers;
    private String filling;

    public CakeDesignSpec(double sizeInLbs, String flavour, int layers, String filling) {
        this.sizeInLbs = sizeInLbs;
        this.flavour = flavour;
        this.layers = layers;
        this.filling = filling;
    }

    public double getSizeInLbs() { return sizeInLbs; }
    public void setSizeInLbs(double sizeInLbs) { this.sizeInLbs = sizeInLbs; }

    public String getFlavour() { return flavour; }
    public void setFlavour(String flavour) { this.flavour = flavour; }

    public int getLayers() { return layers; }
    public void setLayers(int layers) { this.layers = layers; }

    public String getFilling() { return filling; }
    public void setFilling(String filling) { this.filling = filling; }

    @Override
    public String toString() {
        return sizeInLbs + " lbs " + flavour + " (" + layers + " layers)";
    }
}
