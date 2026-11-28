package oop.iub.g14pastryshop.Somiya;

import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.CakeDecoratingTask;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.DecoratorFileManager;
import java.io.IOException;
import java.util.ArrayList;

public class U9_G7_UpdateQueueStatusController {
    @FXML private ComboBox<String> newStatusCombo;
    @FXML private Label statusInfoLabel;
    @FXML private TableView<CakeDecoratingTask> queueTable;
    @FXML private TableColumn<CakeDecoratingTask, String> taskIdCol, orderIdCol, dateCol, statusCol;

    private ArrayList<CakeDecoratingTask> tasks;

    @FXML
    public void initialize() {
        newStatusCombo.getItems().addAll("Queued", "In Decoration", "Ready for Delivery", "Completed");

        taskIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTaskId()));
        orderIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getOrderId()));
        dateCol.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getDeliveryDate())));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        tasks = DecoratorFileManager.loadTasks();
        queueTable.getItems().setAll(tasks);
    }

    @FXML
    public void handleUpdateStatus() {
        CakeDecoratingTask selected = queueTable.getSelectionModel().getSelectedItem();
        String newStatus = newStatusCombo.getValue();
        if (selected == null || newStatus == null) {
            statusInfoLabel.setText("Please select a row from the table AND choose a new status!");
            return;
        }
        selected.setStatus(newStatus);
        DecoratorFileManager.saveTasks(tasks);
        queueTable.refresh();
        statusInfoLabel.setText("Updated Task " + selected.getTaskId() + " to '" + newStatus + "'!");
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
