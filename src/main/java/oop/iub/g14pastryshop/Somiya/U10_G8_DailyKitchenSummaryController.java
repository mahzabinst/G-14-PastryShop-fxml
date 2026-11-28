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

public class U10_G8_DailyKitchenSummaryController {
    @FXML private Label totalLogsLabel, totalCostLabel;
    @FXML private TableView<KitchenLogActivity> summaryTable;
    @FXML private TableColumn<KitchenLogActivity, String> idCol, staffCol, statusCol;
    @FXML private TableColumn<KitchenLogActivity, Number> costCol;

    private ArrayList<KitchenLogActivity> logs;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getLogId()));
        staffCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStaffInCharge()));
        costCol.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().calculateOperationalCost()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        logs = KitchenFileManager.loadLogs();
        summaryTable.getItems().setAll(logs);
        handleGenerateSummary();
    }

    @FXML
    public void handleGenerateSummary() {
        double totalCost = 0.0;
        for (KitchenLogActivity l : logs) {
            totalCost += l.calculateOperationalCost();
        }
        totalLogsLabel.setText("Total Logs: " + logs.size());
        totalCostLabel.setText("Total Operational Cost: " + totalCost + " BDT");
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/KitchenHeadDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
