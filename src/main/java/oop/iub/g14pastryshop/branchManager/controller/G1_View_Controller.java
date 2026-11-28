package oop.iub.g14pastryshop.branchManager.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import oop.iub.g14pastryshop.nonuser.OrderlistDummy;
import oop.iub.g14pastryshop.nonuser.Utility.AppendableObjectOutputStream;
import oop.iub.g14pastryshop.branchManager.model.DeliveryAssignment;

import java.io.*;
import java.time.LocalDate;

import static oop.iub.g14pastryshop.nonuser.Utility.Alert.showAlert;
import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;
import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.newStage;

public class G1_View_Controller {

    @javafx.fxml.FXML
    private Label orderedDateLABEL;

    @javafx.fxml.FXML
    private Label orderIdLABEL;

    @javafx.fxml.FXML
    private ComboBox<String> assignDeliveryCOMBOBOX;

    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, String> nameCOL;

    @javafx.fxml.FXML
    private Label addressLABEL;

    @javafx.fxml.FXML
    private Label paymentMethodLABEL;

    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, LocalDate> orderedDateCOL;

    @javafx.fxml.FXML
    private Label nameLABEL;

    @javafx.fxml.FXML
    private TableView<DeliveryAssignment> orderlistTableView;

    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, String> orderIdCOL;

    @javafx.fxml.FXML
    private TableColumn<DeliveryAssignment, String> payMethodCOL;

    @javafx.fxml.FXML
    private VBox stage2;

    @javafx.fxml.FXML
    private VBox stage1;

    @javafx.fxml.FXML
    public void initialize() {

        orderIdCOL.setCellValueFactory(
                new PropertyValueFactory<>("orderId"));

        nameCOL.setCellValueFactory(
                new PropertyValueFactory<>("customerName"));

        payMethodCOL.setCellValueFactory(
                new PropertyValueFactory<>("paymentMethod"));

        orderedDateCOL.setCellValueFactory(
                new PropertyValueFactory<>("activityDate"));

        assignDeliveryCOMBOBOX.getItems().addAll(
                "Karim", "Salam", "Jamal");

        stage2.setVisible(false);
        stage2.setManaged(false);
    }

    @javafx.fxml.FXML
    public void refreshButton(ActionEvent actionEvent) {

        orderlistTableView.getItems().clear();

        loadOrders();

        if (orderlistTableView.getItems().isEmpty()) {
            showAlert(Alert.AlertType.INFORMATION,
                    "No pending orders found.");
        }
    }

    private void loadOrders() {

        DeliveryAssignment[] orders = OrderlistDummy.getOrders();

        for (DeliveryAssignment d : orders) {

            if (!isAssigned(d.getOrderId())) {
                orderlistTableView.getItems().add(d);
            }
        }
    }

    private boolean isAssigned(String orderId) {

        File file = new File("AssignedOrders.bin");

        if (!file.exists()) {
            return false;
        }

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            while (true) {

                DeliveryAssignment d =
                        (DeliveryAssignment) ois.readObject();

                if (d.getOrderId().equals(orderId)) {
                    return true;
                }
            }

        } catch (EOFException e) {

            return false;

        } catch (IOException | ClassNotFoundException e) {

            e.printStackTrace();
            return false;
        }
    }

    @javafx.fxml.FXML
    public void backBUTTON(ActionEvent actionEvent) {

        stage2.setVisible(false);
        stage2.setManaged(false);

        stage1.setVisible(true);
        stage1.setManaged(true);
    }

    @javafx.fxml.FXML
    public void readyForDeliveryButton(ActionEvent actionEvent) {

        DeliveryAssignment selected =
                orderlistTableView.getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Please select an order first.");
            return;
        }

        selected.setStatus("Ready");

        orderIdLABEL.setText(selected.getOrderId());
        nameLABEL.setText(selected.getCustomerName());
        addressLABEL.setText(selected.getCustomerAddress());
        paymentMethodLABEL.setText(selected.getPaymentMethod());
        orderedDateLABEL.setText(
                selected.getActivityDate().toString());

        stage1.setVisible(false);
        stage1.setManaged(false);

        stage2.setVisible(true);
        stage2.setManaged(true);
    }

    @javafx.fxml.FXML
    public void backButton(ActionEvent actionEvent) throws IOException {

        navigate(actionEvent,
                "/oop/iub/g14pastryshop/nabilah/u1_dashboardView.fxml");
    }

    @javafx.fxml.FXML
    public void assignedBUTTON(ActionEvent actionEvent) {

        DeliveryAssignment selected =
                orderlistTableView.getSelectionModel()
                        .getSelectedItem();

        String driver = assignDeliveryCOMBOBOX.getValue();

        if (selected == null || driver == null) {

            showAlert(Alert.AlertType.WARNING,
                    "Please select an order and delivery man.");
            return;
        }

        selected.setDriverName(driver);
        selected.setStatus("Assigned");

        File file = new File("AssignedOrders.bin");

        try {

            FileOutputStream fos =
                    new FileOutputStream(file, file.exists());

            ObjectOutputStream oos;

            if (file.length() == 0) {
                oos = new ObjectOutputStream(fos);
            } else {
                oos = new AppendableObjectOutputStream(fos);
            }

            oos.writeObject(selected);
            oos.close();

            orderlistTableView.getItems().remove(selected);

            Alert b = new Alert(Alert.AlertType.INFORMATION);
            b.setContentText("Assigned Successfully");
            b.show();

            newStage(actionEvent,
                    "/oop/iub/g14pastryshop/nabilah/u1_G1_Order_ReView.fxml");

        } catch (IOException e) {

            e.printStackTrace();

            showAlert(Alert.AlertType.ERROR,
                    "Could not save assigned order.");
        }
    }
}