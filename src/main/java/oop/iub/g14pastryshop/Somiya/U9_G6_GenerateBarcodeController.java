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

public class U9_G6_GenerateBarcodeController {
    @FXML private ComboBox<String> taskCombo;
    @FXML private Label barcodeResultLabel;
    @FXML private TableView<CakeDecoratingTask> barcodeTable;
    @FXML private TableColumn<CakeDecoratingTask, String> taskIdCol, orderIdCol, barcodeCol;

    private ArrayList<CakeDecoratingTask> tasks;

    @FXML
    public void initialize() {
        taskIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTaskId()));
        orderIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getOrderId()));
        barcodeCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().generateBarcode()));

        tasks = DecoratorFileManager.loadTasks();
        for (CakeDecoratingTask t : tasks) {
            taskCombo.getItems().add(t.getTaskId());
        }
        barcodeTable.getItems().setAll(tasks);
    }

    @FXML
    public void handleGenerateBarcode() {
        String id = taskCombo.getValue();
        if (id == null) {
            barcodeResultLabel.setText("SELECT A TASK FIRST");
            return;
        }
        for (CakeDecoratingTask t : tasks) {
            if (t.getTaskId().equals(id)) {
                barcodeResultLabel.setText("|||| " + t.generateBarcode() + " ||||");
                break;
            }
        }
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
