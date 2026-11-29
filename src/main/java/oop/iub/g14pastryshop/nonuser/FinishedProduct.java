package oop.iub.g14pastryshop.nonuser;

// ADDED: Serializable import so FinishedProduct maintains serialization compatibility with InventoryItem
import java.io.Serializable;

public class FinishedProduct extends InventoryItem implements Serializable { // CHANGED: Explicitly ensured Serializable alignment
    private static final long serialVersionUID = 1L;

    private final String recipeID;

    public FinishedProduct(
            String itemID,
            String sku,
            String name,
            double quantity,
            double unitPrice,
            String recipeID,
            String conditionStatus,
            boolean newlyAdded
    ) {
        // CHANGED: Verified super() arguments match InventoryItem constructor order and types
        super(itemID, sku, name, quantity, unitPrice, conditionStatus, newlyAdded);
        this.recipeID = recipeID;
    }

    public String getRecipeDetails() {
        return "Recipe ID: " + recipeID;
    }

    @Override
    public double calculateValuation() {
        // CHANGED: Guarded against negative values just in case invalid inputs are passed
        return Math.max(0.0, quantity) * Math.max(0.0, unitPrice);
    }

    public String getRecipeID() {
        return recipeID;
    }
}