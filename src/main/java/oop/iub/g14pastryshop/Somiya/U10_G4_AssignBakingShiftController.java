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

public class U10_G4_AssignBakingShiftController {
    @FXML private ComboBox<String> logCombo, shiftCombo;
    @FXML private TextField newStaffField;
    @FXML private Label msgLabel;
    @FXML private TableView<KitchenLogActivity> shiftTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, statusCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        shiftCombo.getItems().addAll("Morning Shift (7AM-3PM)", "Evening Shift (3PM-11PM)", "Night Prep Shift");
        shiftCombo.setValue("Morning Shift (7AM-3PM)");

        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        logs = KitchenFileManager.loadLogs();
        shiftTable.getItems().setAll(logs);
        for (KitchenLogActivity l : logs) {
            logCombo.getItems().add(l.getLogId());
        }
    }

    @FXML
    public void handleAssignShift() {
        String selectedId = logCombo.getValue();
        if (selectedId == null || newStaffField.getText().isEmpty()) {
            msgLabel.setText("Please select a Log ID and enter Staff Name!");
            return;
        }
        for (KitchenLogActivity l : logs) {
            if (l.getLogId().equals(selectedId)) {
                l.setStaffInCharge(newStaffField.getText());
                l.setStatus("Assigned: " + shiftCombo.getValue());
                break;
            }
        }
        KitchenFileManager.saveLogs(logs);
        shiftTable.getItems().setAll(logs);
        msgLabel.setText("Shift Assigned to " + newStaffField.getText());
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
