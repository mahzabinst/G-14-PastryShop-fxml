package oop.iub.g14pastryshop.branchManager.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.model.BranchProduct;
import oop.iub.g14pastryshop.nonuser.ProductDummy;
import java.io.*;
import java.util.Objects;
import static oop.iub.g14pastryshop.nonuser.Utility.Alert.showAlert;
import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class G4_ProductAvailability_ViewController {
    private static final String FILE_NAME = "branch_manager_data.bin";

    @javafx.fxml.FXML
    private TableColumn<BranchProduct, String> itemIdCol;
    @javafx.fxml.FXML
    private RadioButton availableRadioButton;
    @javafx.fxml.FXML
    private TableColumn<BranchProduct, Integer> stockQtyCol;
    @javafx.fxml.FXML
    private ToggleGroup availabilityToggleGroup;
    @javafx.fxml.FXML
    private Label statusMessageLabel;
    @javafx.fxml.FXML
    private RadioButton outOfStockRadioButton;
    @javafx.fxml.FXML
    private TableView<BranchProduct> productCatalogTableView;
    @javafx.fxml.FXML
    private TableColumn<BranchProduct, String> availabilityStatusCol;
    @javafx.fxml.FXML
    private TableColumn<BranchProduct, String> productNameCol;

    @javafx.fxml.FXML
    public void initialize() {

        if (availabilityToggleGroup == null) {
            availabilityToggleGroup = new ToggleGroup();
        }
        availableRadioButton.setToggleGroup(availabilityToggleGroup);
        outOfStockRadioButton.setToggleGroup(availabilityToggleGroup);
        availabilityToggleGroup.selectToggle(null);

        itemIdCol.setCellValueFactory(new PropertyValueFactory<>("itemId"));
        productNameCol.setCellValueFactory(new PropertyValueFactory<>("productName"));
        stockQtyCol.setCellValueFactory(new PropertyValueFactory<>("stockQty"));
        availabilityStatusCol.setCellValueFactory(new PropertyValueFactory<>("availabilityStatus"));

        loadTable();

        if (productCatalogTableView.getItems().isEmpty()) {
            saveAll(ProductDummy.getProducts());
            loadTable();
        }
        statusMessageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void updateStatusButton(ActionEvent actionEvent) {
        BranchProduct selected = productCatalogTableView.getSelectionModel().getSelectedItem();
        Toggle selectedToggle = availabilityToggleGroup.getSelectedToggle();

        if (selected == null || selectedToggle == null) {
            showAlert(Alert.AlertType.ERROR, "Please select a product and availability status first!");
            return;
        }

        if (availableRadioButton.isSelected()) {
            selected.setAvailabilityStatus("Available");
        } else {
            selected.setAvailabilityStatus("Out of Stock");
        }

        BranchProduct[] all = productCatalogTableView.getItems().toArray(new BranchProduct[0]);

        if (saveAll(all)) {
            loadTable();
            statusMessageLabel.setText(selected.getProductName() + " is now " + selected.getAvailabilityStatus() + ".");
            showAlert(Alert.AlertType.INFORMATION, "Availability status updated successfully!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Could not update the status. Please try again.");
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButton(ActionEvent actionEvent) {
        try {
            navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_dashboardView.fxml");
        } catch (IOException e){
            showAlert(Alert.AlertType.ERROR, "Could not load the dashboard.");
        }
    }

    private void loadTable() {
        productCatalogTableView.getItems().clear();

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                BranchProduct p = (BranchProduct) ois.readObject();
                productCatalogTableView.getItems().add(p);
            }
        } catch (EOFException e){
            //
        } catch (IOException | ClassNotFoundException e){
            productCatalogTableView.getItems().clear();
        }
    }

    private boolean saveAll(BranchProduct[] products) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            for (BranchProduct p : products) {
                oos.writeObject(p);
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}