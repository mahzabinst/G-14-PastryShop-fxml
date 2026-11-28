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

public class U9_G2_SetOrderPriorityController {
    @FXML private ComboBox<String> taskComboBox, eventTypeCombo, priorityCombo;
    @FXML private Label statusMsgLabel;
    @FXML private TableView<CakeDecoratingTask> priorityTable;
    @FXML private TableColumn<CakeDecoratingTask, String> taskIdCol, orderIdCol, deadlineCol, priorityStatusCol;

    private ArrayList<CakeDecoratingTask> taskList;

    @FXML
    public void initialize() {
        eventTypeCombo.getItems().addAll("Wedding", "Corporate Event", "Birthday", "Regular Order");
        priorityCombo.getItems().addAll("HIGH PRIORITY", "MEDIUM PRIORITY", "LOW PRIORITY");

        taskIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTaskId()));
        orderIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getOrderId()));
        deadlineCol.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getDeliveryDate())));
        priorityStatusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        taskList = DecoratorFileManager.loadTasks();
        for (CakeDecoratingTask t : taskList) {
            taskComboBox.getItems().add(t.getTaskId());
        }
        priorityTable.getItems().setAll(taskList);
    }

    @FXML
    public void handleSetPriority() {
        String id = taskComboBox.getValue();
        String event = eventTypeCombo.getValue();
        String priority = priorityCombo.getValue();
        if (id == null || event == null || priority == null) {
            statusMsgLabel.setText("Please select Task ID, Event Type, and Priority!");
            return;
        }
        for (CakeDecoratingTask t : taskList) {
            if (t.getTaskId().equals(id)) {
                t.setStatus(priority + " (" + event + ")");
                break;
            }
        }
        DecoratorFileManager.saveTasks(taskList);
        priorityTable.getItems().setAll(taskList);
        statusMsgLabel.setText("Updated Task " + id + " to " + priority);
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
