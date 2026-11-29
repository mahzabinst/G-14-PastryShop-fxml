package oop.iub.g14pastryshop.deliveryDriver.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import oop.iub.g14pastryshop.branchManager.model.DeliveryAssignment;

import java.io.*;
import java.time.LocalDate;

import static oop.iub.g14pastryshop.nonuser.Utility.Alert.showAlert;
import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class G1_MyDeliveries_ViewController
{
    private static final String FILE_NAME = "AssignedOrders.bin";

    @javafx.fxml.FXML
    private ComboBox<String> statusFilterComboBox;
    @javafx.fxml.FXML
    private Label statusMessageLabel;
    @javafx.fxml.FXML
    private TableView<DeliveryAssignment> assignedDeliveriesTableView;
    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, String> customerNameCol;
    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, LocalDate> orderDateCol;
    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, String> deliveryAddressCol;
    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, Double> codAmountCol;
    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, String> deliveryStatusCol;
    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, String> orderIdCol;

    @javafx.fxml.FXML
    public void initialize() {

        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        orderDateCol.setCellValueFactory(new PropertyValueFactory<>("activityDate"));
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        deliveryAddressCol.setCellValueFactory(new PropertyValueFactory<>("customerAddress"));
        deliveryStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        statusFilterComboBox.getItems().addAll("All", "Assigned", "Out for Delivery", "Delivered");
        statusFilterComboBox.setValue("All");

        loadDeliveries("All");
        statusMessageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void applyFilterButton(ActionEvent actionEvent) {
        String status = statusFilterComboBox.getValue();
        if (status == null) {
            showAlert(Alert.AlertType.WARNING, "Please select a status filter.");
            return;
        }
        loadDeliveries(status);

        int count = assignedDeliveriesTableView.getItems().size();
        if (count == 0) {
            statusMessageLabel.setText("Filter: " + status + " | No deliveries found.");
        } else {
            statusMessageLabel.setText("Filter: " + status + " | " + count + " order(s) found.");
        }
    }

    @javafx.fxml.FXML
    public void resetFilterButton(ActionEvent actionEvent) {
        statusFilterComboBox.setValue("All");
        loadDeliveries("All");
        statusMessageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void viewOrderDetailsButton(ActionEvent actionEvent) {
        DeliveryAssignment d = assignedDeliveriesTableView.getSelectionModel().getSelectedItem();
        if (d == null) {
            showAlert(Alert.AlertType.WARNING, "Please select an order first!");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION,
                "Order ID: " + d.getOrderId() + "\n" +
                        "Pickup Branch: " + d.getBranchName() + "\n" +
                        "Customer Name: " + d.getCustomerName() + "\n" +
                        "Delivery Address: " + d.getCustomerAddress() + "\n" +
                        "Payment Method: " + d.getPaymentMethod() + "\n" +
                        "Order Date: " + d.getActivityDate() + "\n" +
                        "Assignment Status: " + d.getStatus());
    }

    @javafx.fxml.FXML
    public void backToDashboardButton(ActionEvent actionEvent) {
        try {
            navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u8_dashboardView.fxml");
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Could not load the dashboard.");
        }
    }

    private String getLoggedInDriverName() {
        return null;
    }

    private void loadDeliveries(String status) {
        assignedDeliveriesTableView.getItems().clear();
        String driverName = getLoggedInDriverName();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                DeliveryAssignment d = (DeliveryAssignment) ois.readObject();
                boolean isMine = driverName == null || d.getDriverName().equals(driverName);
                if (isMine && (status.equals("All") || d.getStatus().equals(status))) {
                    assignedDeliveriesTableView.getItems().add(d);
                }
            }
        } catch (EOFException e) {
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}