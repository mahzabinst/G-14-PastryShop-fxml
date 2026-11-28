package oop.iub.g14pastryshop.Somiya;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenFileManager;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenLogActivity;
import java.io.IOException;
import java.util.ArrayList;

public class U10_G7_EventFoodRequirementsController {
    @FXML private ComboBox<String> logCombo;
    @FXML private Label msgLabel;
    @FXML private TableView<KitchenLogActivity> eventTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, statusCol;
    @FXML private TableColumn<KitchenLogActivity, Number> qtyCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        qtyCol.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getBatchQuantity()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        logs = KitchenFileManager.loadLogs();
        eventTable.getItems().setAll(logs);
        for (KitchenLogActivity l : logs) {
            logCombo.getItems().add(l.getLogId());
        }
    }

    @FXML
    public void handleApproveEvent() {
        String selectedId = logCombo.getValue();
        if (selectedId == null) {
            msgLabel.setText("Please select a Log ID first!");
            return;
        }
        for (KitchenLogActivity l : logs) {
            if (l.getLogId().equals(selectedId)) {
                l.setStatus("Approved for Event Catering");
                break;
            }
        }
        KitchenFileManager.saveLogs(logs);
        eventTable.getItems().setAll(logs);
        msgLabel.setText("Approved Event Requirement: " + selectedId);
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
