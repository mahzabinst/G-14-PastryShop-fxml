package oop.iub.g14pastryshop.branchManager.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import oop.iub.g14pastryshop.branchManager.model.EmployeeShift;
import oop.iub.g14pastryshop.nonuser.StaffDummy;
import oop.iub.g14pastryshop.nonuser.Utility.AppendableObjectOutputStream;

import java.io.*;
import java.time.LocalDate;
import java.util.Objects;

import static oop.iub.g14pastryshop.nonuser.Utility.Alert.showAlert;
import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class G5_ShiftManagement_ViewController {

    private static final String FILE_NAME = "branch_shift_data.bin";
    private static final String BRANCH_ID = "B01";
    private static final String BRANCH_NAME = "Dhanmondi";
    private static final double HOURLY_RATE = 150;

    @javafx.fxml.FXML
    private ComboBox<String> shiftTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<EmployeeShift, String> shiftTypeCol;
    @javafx.fxml.FXML
    private TableColumn<EmployeeShift, LocalDate> dateCol;
    @javafx.fxml.FXML
    private Label statusMessageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> staffMemberComboBox;
    @javafx.fxml.FXML
    private TableView<EmployeeShift> shiftTableView;
    @javafx.fxml.FXML
    private TableColumn<EmployeeShift, String> staffCol;
    @javafx.fxml.FXML
    private DatePicker activityDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
        shiftTypeCol.setCellValueFactory(new PropertyValueFactory<>("shiftType"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("activityDate"));
        staffCol.setCellValueFactory(new PropertyValueFactory<>("employeeId"));

        shiftTypeComboBox.getItems().addAll("Morning", "Evening", "Night");

        for (String[] staff : StaffDummy.getStaff()) {
            staffMemberComboBox.getItems().add(staff[0]);
        }
        loadTable();
        statusMessageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void createAndAssignShiftButton(ActionEvent actionEvent) {
        LocalDate date = activityDatePicker.getValue();
        String staffId = staffMemberComboBox.getValue();
        String shiftType = shiftTypeComboBox.getValue();

        if (date == null || staffId == null || shiftType == null) {
            showAlert(Alert.AlertType.WARNING, "Please select Shift Date, Staff ID, and Shift Type!");
            return;
        }
        int hours;
        if (shiftType.equals("Night")) {
            hours = 8;
        } else {
            hours = 6;
        }

        String activityId = String.format("SH%03d", shiftTableView.getItems().size() + 1);

        EmployeeShift shift = new EmployeeShift(
                activityId, BRANCH_ID, BRANCH_NAME, date,
                staffId, getStaffName(staffId), shiftType,
                hours, HOURLY_RATE);

        if (saveShift(shift)) {
            loadTable();
            statusMessageLabel.setText("Shift assigned successfully!");
            showAlert(Alert.AlertType.INFORMATION, "Shift assigned successfully!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Could not assign the shift. Please try again.");
        }
    }

    @javafx.fxml.FXML
    public void backToDashboardButton(ActionEvent actionEvent) {
        try {
            navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_dashboardView.fxml");
        } catch (IOException e){
            showAlert(Alert.AlertType.ERROR, "Could not load the dashboard.");
        }
    }

    private String getStaffName(String staffId) {
        for (String[] staff : StaffDummy.getStaff()) {
            if (staff[0].equals(staffId)) {
                return staff[1];
            }
        }
        return "";
    }

    private boolean saveShift(EmployeeShift shift) {
        File file = new File(FILE_NAME);
        try (FileOutputStream fos = new FileOutputStream(file, file.exists())) {
            ObjectOutputStream oos;
            if (file.length() == 0) {
                oos = new ObjectOutputStream(fos);
            } else {
                oos = new AppendableObjectOutputStream(fos);
            }
            oos.writeObject(shift);
            oos.close();
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    private void loadTable() {
        shiftTableView.getItems().clear();

        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                EmployeeShift s = (EmployeeShift) ois.readObject();
                shiftTableView.getItems().add(s);
            }
        }catch (EOFException e){
            //
        }catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }
}