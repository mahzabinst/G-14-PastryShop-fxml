package oop.iub.g14pastryshop.nonuser;

public class FinishedProduct extends InventoryItem {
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
        super(itemID, sku, name, quantity, unitPrice, conditionStatus, newlyAdded);
        this.recipeID = recipeID;
    }

    public String getRecipeDetails() {
        return "Recipe ID: " + recipeID;
    }

    @Override
    public double calculateValuation() {
        return quantity * unitPrice;
    }

    public String getRecipeID() {
        return recipeID;
    }
}