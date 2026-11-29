package oop.iub.g14pastryshop.deliveryDriver.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.deliveryDriver.model.DeliveryOrderRepository;
import java.io.IOException;

import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class G6_ReportIssue_ViewController {

    @FXML
    private TextArea driverRemarksTextArea;
    @FXML
    private DatePicker incidentDatePicker;
    @FXML
    private RadioButton notifyBranchManagerRadioButton;
    @FXML
    private ComboBox<String> orderIdComboBox;
    @FXML
    private ComboBox<String> issueReasonComboBox;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {

        orderIdComboBox.getItems().clear();
        for (var order : DeliveryOrderRepository.getAllOrders()) {
            orderIdComboBox.getItems().add(order.getOrderId());
        }
        issueReasonComboBox.getItems().setAll("Heavy Traffic Jam", "Customer Unreachable", "Vehicle Breakdown", "Wrong Address");
        statusLabel.setText("");
    }

    @FXML
    public void backToDashboardButton(ActionEvent actionEvent) throws IOException {
            navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u8_dashboardView.fxml");
    }

    @FXML
    public void viewReportedDelaysButton(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/nabilah/u8_G6_DelayLogView.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) orderIdComboBox.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Reported Delivery Delays");
            stage.show();
        } catch (IOException | NullPointerException e) {
            statusLabel.setText("Unable to open Delay Log View.");
            e.printStackTrace();
        }
    }


    @FXML
    public void submitDelayReportButton(ActionEvent actionEvent) {
        String orderId = orderIdComboBox.getValue();
        String reason = issueReasonComboBox.getValue();
        String remarks = driverRemarksTextArea.getText();
        if (orderId == null ||
                reason == null ||
                remarks == null ||
                remarks.trim().isEmpty()) {
            statusLabel.setText("Please select a delay reason and enter driver remarks.");
            return;
        }
        boolean saved = DeliveryOrderRepository.submitDelayReport(
                orderId,
                reason,
                remarks.trim()
        );

        if (saved) {statusLabel.setText("Delay report submitted & Branch Manager notified!");

            orderIdComboBox.getItems().remove(orderId);
            issueReasonComboBox.getSelectionModel().clearSelection();
            driverRemarksTextArea.clear();
            if (incidentDatePicker != null) {
                incidentDatePicker.setValue(null);
            }
        } else {
            statusLabel.setText("Failed to save delay report. Please try again.");
        }
    }
}