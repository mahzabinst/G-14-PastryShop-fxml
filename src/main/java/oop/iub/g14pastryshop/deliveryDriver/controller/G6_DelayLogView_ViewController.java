package oop.iub.g14pastryshop.deliveryDriver.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import javafx.beans.property.SimpleStringProperty;
import oop.iub.g14pastryshop.deliveryDriver.model.DeliveryOrder;
import oop.iub.g14pastryshop.deliveryDriver.model.DeliveryOrderRepository;
import java.io.IOException;

public class G6_DelayLogView_ViewController {
    @FXML
    private TableView<DeliveryOrder> delayedOrdersTableView;
    @FXML
    private TableColumn<DeliveryOrder, String> addressCol;
    @FXML
    private TableColumn<DeliveryOrder, String> statusCol;
    @FXML
    private TableColumn<DeliveryOrder, String> customerNameCol;
    @FXML
    private TableColumn<DeliveryOrder, String> orderIdCol;
    @FXML
    private TableColumn<DeliveryOrder, String> reasonCol;
    @FXML
    private TableColumn<DeliveryOrder, String> remarksCol;
    @FXML
    private TableColumn<DeliveryOrder, String> timestampCol;

    @FXML
    public void initialize() {
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        addressCol.setCellValueFactory(new PropertyValueFactory<>("customerAddress"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("deliveryStatus"));
        if (reasonCol != null) {
            reasonCol.setCellValueFactory(new PropertyValueFactory<>("delayReason"));
        }

        if (remarksCol != null) {
            remarksCol.setCellValueFactory(new PropertyValueFactory<>("driverRemarks"));
        }

        if (timestampCol != null) {
            timestampCol.setCellValueFactory(cellData -> {
                if (cellData.getValue().getDelayReportedAt() == null) {
                    return new SimpleStringProperty("");
                }
                return new SimpleStringProperty(cellData.getValue().getDelayReportedAt().toString());
            });
        }
        delayedOrdersTableView.getItems().setAll(DeliveryOrderRepository.getDelayedOrders());
    }


    @FXML
    public void backToReportFormButton(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/nabilah/u8_G6_ReportIssue.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) delayedOrdersTableView.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Report Delivery Issue");
            stage.show();
        } catch (IOException | NullPointerException e) {
            e.printStackTrace();
        }
    }
}