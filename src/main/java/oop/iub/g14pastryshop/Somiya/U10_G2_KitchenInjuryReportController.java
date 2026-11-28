package oop.iub.g14pastryshop.Somiya;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.kitchenHead.InjuryLogEntry;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenFileManager;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenLogActivity;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class U10_G2_KitchenInjuryReportController {
    @FXML private TextField logIdField, staffField, incidentField, aidField;
    @FXML private ComboBox<String> severityCombo;
    @FXML private Label msgLabel;
    @FXML private TableView<KitchenLogActivity> injuryTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, summaryCol, statusCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        severityCombo.getItems().addAll("Low", "Moderate", "Critical");
        severityCombo.setValue("Low");

        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        summaryCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().generateSafetyAuditSummary()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        logs = KitchenFileManager.loadLogs();
        injuryTable.getItems().setAll(logs);
    }

    @FXML
    public void handleSaveInjury() {
        if (logIdField.getText().isEmpty() || incidentField.getText().isEmpty()) {
            msgLabel.setText("Please enter Log ID and Incident Type!");
            return;
        }
        InjuryLogEntry injury = new InjuryLogEntry(
                logIdField.getText(),
                staffField.getText(),
                0.0,
                LocalDate.now(),
                "Injury Reported",
                incidentField.getText(),
                severityCombo.getValue(),
                aidField.getText()
        );
        logs.add(injury);
        KitchenFileManager.saveLogs(logs);
        injuryTable.getItems().setAll(logs);
        msgLabel.setText("Injury Logged! Hazard Free: " + injury.isHazardFree());
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
