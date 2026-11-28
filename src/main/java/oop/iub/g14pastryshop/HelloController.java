package oop.iub.g14pastryshop;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import oop.iub.g14pastryshop.nonuser.InventoryItem;
import oop.iub.g14pastryshop.nonuser.RawIngredient;
import oop.iub.g14pastryshop.user.User;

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

    private final User currentUser = new User("InventoryManager", "Manager");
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
        String sku = name.toUpperCase().replaceAll("\\s+", "-") + "-" + (ingredientList.size() + 1);
        RawIngredient ingredient = new RawIngredient(
                id,
                sku,
                name,
                "DefaultSupplier",
                price,
                quantity,
                LocalDate.now().plusDays(14),
                "Normal",
                true
        );

        ingredientList.add(ingredient);
        allItems.add(ingredient);
        FileRepository.saveStock(new ArrayList<>(allItems));
        refreshListView(ingredientList);

        double total = ingredient.calculateValuation();
        welcomeText.setText(name + " | Price: " + ingredient.getUnitPrice()
                + " | Qty: " + ingredient.getQuantity()
                + " | Total: " + total
                + " | User: " + currentUser);

        skuField.clear();
        quantityField.clear();
        priceField.clear();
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
        welcomeText.setText("Showing " + filtered.size() + " damaged/spoiled/rotten item(s) | User: " + currentUser);
    }

    @FXML
    protected void onShowAllIngredients() {
        refreshListView(ingredientList);
        welcomeText.setText("Showing all " + ingredientList.size() + " item(s) | User: " + currentUser);
    }

    @FXML
    protected void onMarkSelectedSpoiled() {
        if (ingredientListView == null) {
            return;
        }
        int idx = ingredientListView.getSelectionModel().getSelectedIndex();
        if (idx < 0 || idx >= displayedIngredients.size()) {
            welcomeText.setText("Select an item from the list first.");
            return;
        }

        RawIngredient target = displayedIngredients.get(idx);
        target.setConditionStatus("Spoiled");
        target.setQuantity(Math.max(0.0, target.getQuantity() - 1.0));
        FileRepository.saveStock(new ArrayList<>(allItems));
        refreshListView(displayedIngredients);
        welcomeText.setText("Marked " + target.getName() + " as Spoiled | User: " + currentUser);
    }

    @FXML
    public void initialize() {
        ArrayList<InventoryItem> loadedItems = FileRepository.loadStock();
        allItems.clear();
        allItems.addAll(loadedItems);

        ingredientList.clear();
        for (InventoryItem item : loadedItems) {
            if (item instanceof RawIngredient raw) {
                ingredientList.add(raw);
            }
        }

        welcomeText.setText("Loaded " + ingredientList.size() + " item(s) from storage. | User: " + currentUser);
        refreshListView(ingredientList);
    }

    private void refreshListView(List<RawIngredient> itemsToShow) {
        displayedIngredients = new ArrayList<>(itemsToShow);
        if (ingredientListView == null) {
            return;
        }
        ingredientListView.getItems().clear();
        for (RawIngredient raw : displayedIngredients) {
            ingredientListView.getItems().add(raw.toString());
        }
    }
}