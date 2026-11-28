package oop.iub.g14pastryshop.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class CakeDecoratorViewController {

    @FXML private TextField taskIdField;
    @FXML private TextField customerNameField;
    @FXML private ComboBox<String> cakeTypeComboBox;
    @FXML private TextField flavourField;
    @FXML private TextField weightField;
    @FXML private DatePicker deliveryDatePicker;

    @FXML private TableView<CakeDecoratingTask> decoratorTableView;
    @FXML private TableColumn<CakeDecoratingTask, String> colTaskId;
    @FXML private TableColumn<CakeDecoratingTask, String> colCustomer;
    @FXML private TableColumn<CakeDecoratingTask, String> colEvent;
    @FXML private TableColumn<CakeDecoratingTask, LocalDate> colDeadline;
    @FXML private TableColumn<CakeDecoratingTask, String> colStatus;

    @FXML private Label summaryLabel;

    private ArrayList<CakeDecoratingTask> taskList;

    @FXML
    public void initialize() {
        cakeTypeComboBox.getItems().addAll("Custom Theme Cake", "Standard Catalog Cake");

        colTaskId.setCellValueFactory(new PropertyValueFactory<>("taskId"));
        colCustomer.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        colEvent.setCellValueFactory(new PropertyValueFactory<>("eventType"));
        colDeadline.setCellValueFactory(new PropertyValueFactory<>("deliveryDeadline"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        taskList = DecoratorFileManager.loadTasks();
        decoratorTableView.getItems().addAll(taskList);
        summaryLabel.setText("Total Tasks: " + taskList.size());
    }

    @FXML
    public void addTaskButtonOnAction(ActionEvent event) {
        String id = taskIdField.getText();
        String customer = customerNameField.getText();
        String type = cakeTypeComboBox.getValue();
        String flavour = flavourField.getText();
        LocalDate date = deliveryDatePicker.getValue();

        if (id.isEmpty() || customer.isEmpty() || type == null || flavour.isEmpty() || weightField.getText().isEmpty() || date == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill up all fields!");
            alert.show();
            return;
        }

        // Input must be numeric only (e.g., 2.5) to avoid NumberFormatException
        double weight = Double.parseDouble(weightField.getText());
        CakeDesignSpec spec = new CakeDesignSpec(weight, flavour, 2, "Cream");
        CakeDecoratingTask newTask;

        if (type.equals("Custom Theme Cake")) {
            newTask = new CustomThemeCakeTask(id, customer, "Birthday", date, "Pending", spec, "Special Theme", "Happy Birthday", 500.0);
        } else {
            newTask = new StandardCatalogCakeTask(id, customer, "Regular", date, "Pending", spec, "CAT-01", "Rosette");
        }

        taskList.add(newTask);
        decoratorTableView.getItems().add(newTask);

        DecoratorFileManager.saveTasks(taskList);
        summaryLabel.setText("Total Tasks: " + taskList.size());
    }
    @FXML
    public void switchToKitchenHead(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/KitchenHeadView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 868, 594);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}
