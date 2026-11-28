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

public class U10_G3_IngredientWastageController {
    @FXML private ComboBox<String> logCombo;
    @FXML private TextField wastageNoteField;
    @FXML private Label msgLabel;
    @FXML private TableView<KitchenLogActivity> wastageTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, dateCol, statusCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        dateCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogDate().toString()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        logs = KitchenFileManager.loadLogs();
        wastageTable.getItems().setAll(logs);
        for (KitchenLogActivity l : logs) {
            logCombo.getItems().add(l.getLogId());
        }
    }

    @FXML
    public void handleLogWastage() {
        String selectedId = logCombo.getValue();
        if (selectedId == null || wastageNoteField.getText().isEmpty()) {
            msgLabel.setText("Please select a Log ID and enter wastage details!");
            return;
        }
        for (KitchenLogActivity l : logs) {
            if (l.getLogId().equals(selectedId)) {
                l.setStatus("Wastage Recorded: " + wastageNoteField.getText());
                break;
            }
        }
        KitchenFileManager.saveLogs(logs);
        wastageTable.getItems().setAll(logs);
        msgLabel.setText("Updated Wastage Record for " + selectedId);
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
