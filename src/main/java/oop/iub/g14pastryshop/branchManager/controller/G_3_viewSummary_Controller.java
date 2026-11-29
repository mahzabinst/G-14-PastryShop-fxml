package oop.iub.g14pastryshop.branchManager.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import oop.iub.g14pastryshop.branchManager.model.BranchActivity;
import oop.iub.g14pastryshop.nonuser.ActivityDummy;
import oop.iub.g14pastryshop.nonuser.model.BranchSales;
import oop.iub.g14pastryshop.nonuser.SalesDummy;
import oop.iub.g14pastryshop.nonuser.Utility.AppendableObjectOutputStream;
import java.io.*;
import java.time.LocalDate;
import static oop.iub.g14pastryshop.nonuser.Utility.Alert.showAlert;
import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class G_3_viewSummary_Controller {

    @javafx.fxml.FXML
    private TableColumn<BranchActivity, String> idCOL;
    @javafx.fxml.FXML
    private TableColumn<BranchActivity, String> branchCOL;
    @javafx.fxml.FXML
    private Label salesResultLBL;
    @javafx.fxml.FXML
    private TableColumn<BranchActivity, LocalDate> dateCOL;
    @javafx.fxml.FXML
    private TableColumn<BranchActivity, Double> opCostCOL;
    @javafx.fxml.FXML
    private TableView<BranchActivity> summaryTABLEVIEW;
    @javafx.fxml.FXML
    private ComboBox<String> branchfilterCOMBO;

    private String currentBranch = null;

    @javafx.fxml.FXML
    public void initialize() {

        idCOL.setCellValueFactory(new PropertyValueFactory<>("activityId"));
        branchCOL.setCellValueFactory(new PropertyValueFactory<>("branchName"));
        opCostCOL.setCellValueFactory(new PropertyValueFactory<>("operationalCost"));
        dateCOL.setCellValueFactory(new PropertyValueFactory<>("activityDate"));

        branchfilterCOMBO.getItems().addAll("All", "Dhanmondi", "Gulshan", "Uttara");
        branchfilterCOMBO.setValue("All");
        loadActivities("All");
        salesResultLBL.setText("");
    }

    @javafx.fxml.FXML
    public void filterButton(ActionEvent actionEvent) {
        String branch = branchfilterCOMBO.getValue();
        if (branch == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select a branch.");
            return;
        }
        loadActivities(branch);
        if (branch == "All") {
            currentBranch = null;
        }else {
            currentBranch = branch;
        }
        salesResultLBL.setText("");
    }

    private void loadActivities(String branch) {
        summaryTABLEVIEW.getItems().clear();
        for (BranchActivity act : ActivityDummy.getActivities()) {
            if (branch.equals("All") || act.getBranchName().equals(branch)) {
                summaryTABLEVIEW.getItems().add(act);
            }
        }
    }

    private double getTotalSales(String branch) {
        double sales = 0;
        for (BranchSales s : SalesDummy.getSales()) {
            if (branch.equals("All") || s.getBranchName().equals(branch)) {
                sales += s.getAmount();
            }
        }
        return sales;
    }

    @javafx.fxml.FXML
    public void calculateBUTTON(ActionEvent actionEvent) {
        if (currentBranch == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select a branch first.");
            return;
        }

        if (summaryTABLEVIEW.getItems().isEmpty()) {
            showAlert(Alert.AlertType.WARNING,
                    "No records to calculate.");
            return;
        }
        double total = 0;
        int saved = 0;
        for (BranchActivity act : summaryTABLEVIEW.getItems()) {
            total += act.getOperationalCost();
            if (saveByDate(act)) {
                saved++;
            }
        }
        double sales = getTotalSales(currentBranch);
        double margin = sales - total;
        salesResultLBL.setText("Sales: " + sales + " | Op cost: " + total + " | Margin: " + margin + " BDT");
        showAlert(Alert.AlertType.INFORMATION,"Operational Summary calculated! " + saved + " record(s) saved.");
    }

    private boolean saveByDate(BranchActivity act) {
        File file = new File("BranchSummary_" + act.getActivityDate() + ".bin");
        if (alreadySaved(file, act.getActivityId())) {
            return false;
        }
        try (FileOutputStream fos = new FileOutputStream(file, file.exists())) {
            ObjectOutputStream oos;
            if (file.length() == 0) {
                oos = new ObjectOutputStream(fos);
            } else {
                oos = new AppendableObjectOutputStream(fos);
            }
            oos.writeObject(act);
            oos.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean alreadySaved(File file, String activityId) {
        if (!file.exists()) {
            return false;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                BranchActivity a = (BranchActivity) ois.readObject();
                if (a.getActivityId().equals(activityId)) {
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
    public void backtoDash(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_dashboardView.fxml");
    }
}