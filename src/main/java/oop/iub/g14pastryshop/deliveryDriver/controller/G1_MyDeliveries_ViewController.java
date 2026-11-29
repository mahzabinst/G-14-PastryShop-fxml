package oop.iub.g14pastryshop.deliveryDriver.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class G1_MyDeliveries_ViewController
{
    @javafx.fxml.FXML
    private TextArea orderDetailsTextArea;
    @javafx.fxml.FXML
    private ComboBox statusFilterComboBox;
    @javafx.fxml.FXML
    private Label statusMessageLabel;
    @javafx.fxml.FXML
    private TableView assignedDeliveriesTableView;
    @javafx.fxml.FXML
    private TableColumn customerNameCol;
    @javafx.fxml.FXML
    private TableColumn orderDateCol;
    @javafx.fxml.FXML
    private TableColumn deliveryAddressCol;
    @javafx.fxml.FXML
    private TableColumn codAmountCol;
    @javafx.fxml.FXML
    private TableColumn deliveryStatusCol;
    @javafx.fxml.FXML
    private TableColumn orderIdCol;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void backToDashboardButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void applyFilterButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDeliveryListButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewOrderDetailsButton(ActionEvent actionEvent) {
    }
}