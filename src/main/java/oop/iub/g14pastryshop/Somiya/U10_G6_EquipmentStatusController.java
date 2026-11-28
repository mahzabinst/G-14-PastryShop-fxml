package oop.iub.g14pastryshop.Somiya;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.kitchenHead.BatchProductionLog;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenFileManager;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenLogActivity;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class U10_G6_EquipmentStatusController {
    @FXML private ComboBox<String> equipmentCombo, conditionCombo;
    @FXML private Label msgLabel;
    @FXML private TableView<KitchenLogActivity> equipmentTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, dateCol, statusCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        equipmentCombo.getItems().addAll("Deck Oven #1", "Convection Oven #2", "Planetary Mixer", "Blast Chiller");
        equipmentCombo.setValue("Deck Oven #1");

        conditionCombo.getItems().addAll("Operational (Normal)", "Needs Calibration", "Maintenance Required");
        conditionCombo.setValue("Operational (Normal)");

        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        dateCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogDate().toString()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        logs = KitchenFileManager.loadLogs();
        equipmentTable.getItems().setAll(logs);
    }

    @FXML
    public void handleLogEquipment() {
        String checkId = "EQP-" + (logs.size() + 101);
        String statusText = equipmentCombo.getValue() + " -> " + conditionCombo.getValue();

        BatchProductionLog eqLog = new BatchProductionLog(
                checkId,
                "Kitchen Head",
                0.0,
                LocalDate.now(),
                statusText,
                "EQ-CHK",
                "Equipment Inspection"
        );
        logs.add(eqLog);
        KitchenFileManager.saveLogs(logs);
        equipmentTable.getItems().setAll(logs);
        msgLabel.setText("Logged: " + statusText);
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
