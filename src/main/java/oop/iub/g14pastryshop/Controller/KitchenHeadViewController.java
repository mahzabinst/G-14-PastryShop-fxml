package oop.iub.g14pastryshop.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.kitchenHead.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class KitchenHeadViewController {

    @FXML private TextField logidtextfield;
    @FXML private TextField quantitytextfield;
    @FXML private TextField staffnametextfield;
    @FXML private ComboBox<String> logtypecombobox;
    @FXML private DatePicker activitydate;

    @FXML private TableView<KitchenLogActivity> kitchentableview;
    @FXML private TableColumn<KitchenLogActivity, String> logidColum;
    @FXML private TableColumn<KitchenLogActivity, Double> quantityColum;
    @FXML private TableColumn<KitchenLogActivity, String> staffnameColum;
    @FXML private TableColumn<KitchenLogActivity, LocalDate> activitydateColumn;

    @FXML private Label summerylabel;

    private ArrayList<KitchenLogActivity> logList;

    // Matched exact fx:id names from FXML to avoid NullPointerException and loaded saved .bin logs

    @FXML
    public void initialize() {
        logtypecombobox.getItems().addAll("Production Batch", "Injury Report");

        logidColum.setCellValueFactory(new PropertyValueFactory<>("logId"));
        quantityColum.setCellValueFactory(new PropertyValueFactory<>("batchQuantity"));
        staffnameColum.setCellValueFactory(new PropertyValueFactory<>("staffInCharge"));
        activitydateColumn.setCellValueFactory(new PropertyValueFactory<>("logDate"));

        logList = KitchenFileManager.loadLogs();
        kitchentableview.getItems().addAll(logList);
        summerylabel.setText("Total Logs: " + logList.size());
    }

    @FXML
    public void addLogButtonOnAction(ActionEvent event) {
        String id = logidtextfield.getText();
        String staff = staffnametextfield.getText();
        String type = logtypecombobox.getValue();
        LocalDate date = activitydate.getValue();

        if (id.isEmpty() || staff.isEmpty() || type == null || date == null || quantitytextfield.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please fill up all fields!");
            alert.show();
            return;
        }

        double qty = Double.parseDouble(quantitytextfield.getText());
        KitchenLogActivity newLog;

        if (type.equals("Production Batch")) {
            newLog = new BatchProductionLog(id, staff, qty, date, "Completed", "B-101", "Chocolate Cake");
        } else {
            newLog = new InjuryLogEntry(id, staff, qty, date, "Reported", "Minor Burn", "Low", "First Aid");
        }

        logList.add(newLog);
        kitchentableview.getItems().add(newLog);

        KitchenFileManager.saveLogs(logList);
        summerylabel.setText("Total Logs: " + logList.size());
    }
    @FXML
    public void switchToCakeDecorator(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/CakeDecoratorView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 850, 580);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}


