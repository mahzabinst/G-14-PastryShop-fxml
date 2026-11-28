package oop.iub.g14pastryshop.branchManager.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

import java.io.IOException;

import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class DashboardViewController
{
    @javafx.fxml.FXML
    private Label branchManagerLabel;

    @javafx.fxml.FXML
    public void initialize() {

    }

    @javafx.fxml.FXML
    public void dailySalesAndOperationalSummaryButton(ActionEvent actionEvent)throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u1_G3_viewSummary.fxml");
    }

    @javafx.fxml.FXML
    public void hygieneComplianceAuditButton(ActionEvent actionEvent) throws IOException {
    }

    @javafx.fxml.FXML
    public void deliveryManagementButton(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u1_G1_View.fxml");
    }

    @javafx.fxml.FXML
    public void staffAttendanceButton(ActionEvent actionEvent) throws IOException {
    }

    @javafx.fxml.FXML
    public void productAvailabilityButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void branchPromotionsButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void shiftManagementButton(ActionEvent actionEvent) {
    }
}