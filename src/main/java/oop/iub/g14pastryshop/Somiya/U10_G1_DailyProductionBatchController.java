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
import oop.iub.g14pastryshop.nonuser.kitchenHead.BatchProductionLog;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenFileManager;
import oop.iub.g14pastryshop.nonuser.kitchenHead.KitchenLogActivity;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class U10_G1_DailyProductionBatchController {
    @FXML private TextField logIdField, staffField, batchNumField, recipeField, qtyField;
    @FXML private Label msgLabel;
    @FXML private TableView<KitchenLogActivity> batchTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, statusCol;
    @FXML private TableColumn<KitchenLogActivity, Number> qtyCol, costCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        qtyCol.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getBatchQuantity()));
        costCol.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().calculateOperationalCost()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        logs = KitchenFileManager.loadLogs();
        batchTable.getItems().setAll(logs);
    }

    @FXML
    public void handleSaveBatch() {
        try {
            double qty = Double.parseDouble(qtyField.getText());
            BatchProductionLog batch = new BatchProductionLog(
                    logIdField.getText(),
                    staffField.getText(),
                    qty,
                    LocalDate.now(),
                    "Batch Completed",
                    batchNumField.getText(),
                    recipeField.getText()
            );
            logs.add(batch);
            KitchenFileManager.saveLogs(logs);
            batchTable.getItems().setAll(logs);
            msgLabel.setText("Production Batch Saved! Cost: " + batch.calculateOperationalCost() + " BDT");
        } catch (Exception ex) {
            msgLabel.setText("Error: Please enter valid numeric Batch Quantity!");
        }
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
