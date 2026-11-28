package oop.iub.g14pastryshop.Somiya;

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

public class U10_G5_HygieneSafetyAuditController {
    @FXML private Label auditSummaryLabel;
    @FXML private TableView<KitchenLogActivity> auditTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, hazardCol, summaryCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        hazardCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().isHazardFree() ? "Yes (Safe)" : "No (Hazard!)"));
        summaryCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().generateSafetyAuditSummary()));

        logs = KitchenFileManager.loadLogs();
        auditTable.getItems().setAll(logs);
    }

    @FXML
    public void handleRunAudit() {
        int safeCount = 0;
        int hazardCount = 0;
        for (KitchenLogActivity l : logs) {
            if (l.isHazardFree()) {
                safeCount++;
            } else {
                hazardCount++;
            }
        }
        auditSummaryLabel.setText("Audit Complete — Safe Logs: " + safeCount + " | Hazards Flagged: " + hazardCount);
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
