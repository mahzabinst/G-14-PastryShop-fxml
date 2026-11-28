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
import oop.iub.g14pastryshop.nonuser.cakeDecorator.CakeDecoratingTask;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.DecoratorFileManager;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class U9_G1_DailyOrderCountController {
    @FXML private DatePicker filterDatePicker;
    @FXML private Label countSummaryLabel;
    @FXML private TableView<CakeDecoratingTask> ordersTable;
    @FXML private TableColumn<CakeDecoratingTask, String> taskIdCol, orderIdCol, dateCol, statusCol;
    @FXML private TableColumn<CakeDecoratingTask, Number> hoursCol;

    private ArrayList<CakeDecoratingTask> allTasks;

    @FXML
    public void initialize() {
        taskIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTaskId()));
        orderIdCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getOrderId()));
        dateCol.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getDeliveryDate())));
        statusCol.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getStatus()));
        hoursCol.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().calculateDecoratingTimeHours()));

        allTasks = DecoratorFileManager.loadTasks();
        handleShowAll();
    }

    @FXML
    public void handleCountOrders() {
        LocalDate selected = filterDatePicker.getValue();
        if (selected == null) {
            countSummaryLabel.setText("Please select a date first!");
            return;
        }
        ArrayList<CakeDecoratingTask> filtered = new ArrayList<>();
        for (CakeDecoratingTask t : allTasks) {
            if (selected.equals(t.getDeliveryDate())) {
                filtered.add(t);
            }
        }
        ordersTable.getItems().setAll(filtered);
        countSummaryLabel.setText("Total Orders for " + selected + ": " + filtered.size());
    }

    @FXML
    public void handleShowAll() {
        ordersTable.getItems().setAll(allTasks);
        countSummaryLabel.setText("Total Orders in Queue: " + allTasks.size());
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
