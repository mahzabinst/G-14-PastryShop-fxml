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
import oop.iub.g14pastryshop.nonuser.cakeDecorator.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class U9_G4_DecoratingProgressController {
    @FXML private TextField taskIdField, orderIdField, flavourField, weightField, layersField, fondantField;
    @FXML private Label msgLabel;
    @FXML private TableView<CakeDecoratingTask> specTable;
    @FXML private TableColumn<CakeDecoratingTask, String> idCol, orderCol, statusCol;
    @FXML private TableColumn<CakeDecoratingTask, Number> timeCol;

    private ArrayList<CakeDecoratingTask> tasks;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTaskId()));
        orderCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getOrderId()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        timeCol.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().calculateDecoratingTimeHours()));

        tasks = DecoratorFileManager.loadTasks();
        specTable.getItems().setAll(tasks);
    }

    @FXML
    public void handleSaveCustomTask() {
        try {
            double weight = Double.parseDouble(weightField.getText());
            int layers = Integer.parseInt(layersField.getText());
            double extraCost = Double.parseDouble(fondantField.getText());

            CakeDesignSpec spec = new CakeDesignSpec(weight, flavourField.getText(), layers, "Buttercream");
            CustomThemeCakeTask task = new CustomThemeCakeTask(
                    taskIdField.getText(),
                    orderIdField.getText(),
                    "Custom Event",
                    LocalDate.now().plusDays(2),
                    "In Decoration",
                    spec,
                    "Custom Theme",
                    "Happy Celebration!",
                    extraCost
            );
            tasks.add(task);
            DecoratorFileManager.saveTasks(tasks);
            specTable.getItems().setAll(tasks);
            msgLabel.setText("Saved & Marked 'In Decoration' successfully!");
        } catch (Exception ex) {
            msgLabel.setText("Error: Check numeric fields (Weight, Layers, Extra Cost)!");
        }
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}