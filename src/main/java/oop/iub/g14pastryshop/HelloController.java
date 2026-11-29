package oop.iub.g14pastryshop;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import oop.iub.g14pastryshop.nonuser.InventoryItem;
import oop.iub.g14pastryshop.nonuser.RawIngredient;
import oop.iub.g14pastryshop.user.Cashier;
import oop.iub.g14pastryshop.user.InventoryManager;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private TextField skuField;
    @FXML
    private TextField quantityField;
    @FXML
    private TextField priceField;
    @FXML
    private ListView<String> ingredientListView;

    private final InventoryManager inventoryManager = new InventoryManager("InventoryManager");
    private final Cashier cashier = new Cashier("Cashier");
    private final List<RawIngredient> ingredientList = new ArrayList<>();
    private final List<InventoryItem> allItems = new ArrayList<>();
    private List<RawIngredient> displayedIngredients = new ArrayList<>();

    @FXML
    protected void onHelloButtonClick() {
        String name = skuField.getText().trim();
        if (name.isEmpty()) {
            welcomeText.setText("Please enter SKU / Item Name.");
            return;
        }

        double quantity;
        double price;
        try {
            quantity = Double.parseDouble(quantityField.getText().trim());
            price = Double.parseDouble(priceField.getText().trim());
        } catch (NumberFormatException e) {
            welcomeText.setText("Please enter valid numbers for Quantity and Price.");
            return;
        }

        String id = "RAW-" + UUID.randomUUID().toString().substring(0, 6);
        String sku = name.toUpperCase().replaceAll("\\s+", "-") + "-" + id.substring(4);

        RawIngredient ingredient = new RawIngredient(
                id,
                sku,
                name,
                quantity,
                price,
                "Normal",
                true,
                "DefaultSupplier",
                quantity
        );

        ingredientList.add(ingredient);
        allItems.add(ingredient);
        inventoryManager.addItem(ingredient);

        persistStock();
        refreshListView(ingredientList);

        double total = ingredient.calculateValuation();
        welcomeText.setText(name + " | Price: " + ingredient.getUnitPrice()
                + " | Qty: " + ingredient.getQuantity()
                + " | Total: " + total
                + " | User: " + inventoryManager);

        skuField.clear();
        quantityField.clear();
        priceField.clear();
    }

    @FXML
    protected void onConfirmCashierOrder() {
        String itemName = skuField.getText().trim();
        if (itemName.isEmpty()) {
            welcomeText.setText("Please enter Item Name to confirm order.");
            return;
        }

        int orderQty;
        try {
            orderQty = Integer.parseInt(quantityField.getText().trim());
        } catch (NumberFormatException e) {
            welcomeText.setText("Please enter a valid whole number for order Quantity.");
            return;
        }

        if (orderQty <= 0) {
            welcomeText.setText("Order quantity must be greater than zero.");
            return;
        }

        Map<String, Double> priceCatalog = buildPriceCatalog();
        double unitPrice = priceCatalog.getOrDefault(itemName, 0.0);
        if (unitPrice <= 0.0) {
            try {
                unitPrice = Double.parseDouble(priceField.getText().trim());
            } catch (NumberFormatException e) {
                welcomeText.setText("Item not found in catalog and no valid price entered.");
                return;
            }
        }

        double totalBill = unitPrice * orderQty;
        String txId = "TX-" + UUID.randomUUID().toString().substring(0, 6);

        try {
            cashier.createCounterSaleBill(txId, "Counter Customer", totalBill, txId, false, "Cash");
            welcomeText.setText("Bill recorded for " + itemName + " | Qty: " + orderQty + " | Total: " + totalBill);
            skuField.clear();
            quantityField.clear();
            priceField.clear();
        } catch (IllegalArgumentException e) {
            welcomeText.setText(e.getMessage());
        }
    }

    private Map<String, Double> buildPriceCatalog() {
        Map<String, Double> catalog = new LinkedHashMap<>();
        for (InventoryItem item : allItems) {
            if (item != null && item.getName() != null) {
                catalog.put(item.getName(), item.getUnitPrice());
            }
        }
        return catalog;
    }

    private void syncRawIngredientList() {
        ingredientList.clear();
        for (InventoryItem item : allItems) {
            if (item instanceof RawIngredient raw) {
                ingredientList.add(raw);
            }
        }
    }

    @FXML
    protected void onFilterDamagedOrRotten() {
        List<RawIngredient> filtered = new ArrayList<>();
        for (RawIngredient raw : ingredientList) {
            String status = raw.getConditionStatus() == null ? "" : raw.getConditionStatus().toLowerCase();
            if (status.contains("damaged") || status.contains("spoiled") || status.contains("rotten")) {
                filtered.add(raw);
            }
        }
        refreshListView(filtered);
        welcomeText.setText("Showing " + filtered.size() + " damaged/spoiled/rotten item(s) | User: " + inventoryManager);
    }

    @FXML
    protected void onFilterLowStock() {
        List<RawIngredient> filtered = new ArrayList<>();
        for (RawIngredient raw : ingredientList) {
            if (raw.isLowStock()) {
                filtered.add(raw);
            }
        }
        refreshListView(filtered);
        welcomeText.setText("Showing " + filtered.size() + " low-stock item(s) | User: " + inventoryManager);
    }

    @FXML
    protected void onShowAllIngredients() {
        refreshListView(ingredientList);
        welcomeText.setText("Showing all " + ingredientList.size() + " item(s) | User: " + inventoryManager);
    }

    @FXML
    protected void onMarkSelectedSpoiled() {
        updateSelectedStatus("Spoiled");
    }

    @FXML
    protected void onMarkSelectedDamaged() {
        updateSelectedStatus("Damaged");
    }

    @FXML
    protected void onMarkSelectedRotten() {
        updateSelectedStatus("Rotten");
    }

    private void updateSelectedStatus(String newStatus) {
        if (ingredientListView == null) {
            return;
        }
        int idx = ingredientListView.getSelectionModel().getSelectedIndex();
        if (idx < 0 || idx >= displayedIngredients.size()) {
            welcomeText.setText("Select an item from the list first.");
            return;
        }

        RawIngredient target = displayedIngredients.get(idx);
        target.setConditionStatus(newStatus);
        target.setQuantity(Math.max(0.0, target.getQuantity() - 1.0));
        target.setQuantityKg(Math.max(0.0, target.getQuantityKg() - 1.0));

        persistStock();
        refreshListView(displayedIngredients);
        welcomeText.setText("Marked " + target.getName() + " as " + newStatus + " | User: " + inventoryManager);
    }

    @FXML

    public void initialize() {
        // CHANGED: Removed FileRepository.loadStock() call since file handling was removed;
        // keeping existing in-memory items in allItems if any were pre-populated.
        ArrayList<InventoryItem> loadedItems = new ArrayList<>(allItems);
        allItems.clear();
        if (!loadedItems.isEmpty()) {
            allItems.addAll(loadedItems);
        }

        ingredientList.clear();
        for (InventoryItem item : allItems) {
            inventoryManager.addItem(item);
            if (item instanceof RawIngredient raw) {
                ingredientList.add(raw);
            }
        }

        // CHANGED: Updated status message to reflect in-memory items instead of file storage
        welcomeText.setText("Loaded " + ingredientList.size() + " item(s) in memory.");
        refreshListView(ingredientList);
    }

    // CHANGED: Replaced duplicate persistStock() methods (lines 241-249) with a single no-file-handling method
    private void persistStock() {
    }

    private void refreshListView(List<RawIngredient> itemsToShow) {
        displayedIngredients = new ArrayList<>(itemsToShow);
        if (ingredientListView == null) {
            return;
        }
        ingredientListView.getItems().clear();
        for (RawIngredient raw : displayedIngredients) {
            String status = raw.getConditionStatus() == null ? "Normal" : raw.getConditionStatus();
            ingredientListView.getItems().add(raw.toString() + " - Qty: " + raw.getQuantity() + " - Status: " + status);
        }
    }
}