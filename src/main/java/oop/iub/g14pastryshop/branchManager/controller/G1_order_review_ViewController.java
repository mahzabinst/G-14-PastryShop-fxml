package oop.iub.g14pastryshop.branchManager.controller;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.branchManager.model.DeliveryAssignment;
import java.io.*;

public class G1_order_review_ViewController
{
    @javafx.fxml.FXML
    private Label orderIDLBL;
    @javafx.fxml.FXML
    private Label customerNameLBL;
    @javafx.fxml.FXML
    private Label manNameLBL;
    @javafx.fxml.FXML
    private Label deliverManID;

    @javafx.fxml.FXML
    public void initialize() {
        File file = new File("AssignedOrders.bin");
        if (!file.exists()) return;

        DeliveryAssignment last = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                last = (DeliveryAssignment) ois.readObject();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (last != null) {
            orderIDLBL.setText(last.getOrderId());
            customerNameLBL.setText(last.getCustomerName());
            manNameLBL.setText(last.getDriverName());
            deliverManID.setText(last.getDriverId());
        }
    }

    @javafx.fxml.FXML
    public void closeButton(ActionEvent actionEvent) {
        Stage stage = (Stage)((Node) actionEvent.getSource()).getScene().getWindow();
        stage.close();
    }
}