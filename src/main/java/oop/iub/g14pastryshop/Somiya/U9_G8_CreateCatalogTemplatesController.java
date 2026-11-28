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
import oop.iub.g14pastryshop.nonuser.cakeDecorator.CakeDesignSpec;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.DecoratorFileManager;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.StandardCatalogCakeTask;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class U9_G8_CreateCatalogTemplatesController {
    @FXML private TextField taskIdField, orderIdField, catalogCodeField;
    @FXML private Label catalogMsgLabel;
    @FXML private TableView<CakeDecoratingTask> catalogTable;
    @FXML private TableColumn<CakeDecoratingTask, String> idCol, orderCol, barcodeCol, statusCol;

    private ArrayList<CakeDecoratingTask> tasks;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTaskId()));
        orderCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getOrderId()));
        barcodeCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().generateBarcode()));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));

        tasks = DecoratorFileManager.loadTasks();
        catalogTable.getItems().setAll(tasks);
    }

    @FXML
    public void handleAddCatalog() {
        if (taskIdField.getText().isEmpty() || catalogCodeField.getText().isEmpty()) {
            catalogMsgLabel.setText("Please enter Task ID and Catalog Code!");
            return;
        }
        CakeDesignSpec defaultSpec = new CakeDesignSpec(2.0, "Vanilla", 2, "Whipped Cream");
        StandardCatalogCakeTask catalogTask = new StandardCatalogCakeTask(
                taskIdField.getText(),
                orderIdField.getText(),
                "Catalog Event",
                LocalDate.now().plusDays(1),
                "Catalog Template Ready",
                defaultSpec,
                catalogCodeField.getText(),
                "Standard Topping"
        );
        tasks.add(catalogTask);
        DecoratorFileManager.saveTasks(tasks);
        catalogTable.getItems().setAll(tasks);
        catalogMsgLabel.setText("Added Standard Catalog Template: " + catalogCodeField.getText());
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}