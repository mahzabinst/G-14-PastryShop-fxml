package oop.iub.g14pastryshop.branchManager.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

import java.io.IOException;

import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class DashboardViewController
{

    @javafx.fxml.FXML
    public void initialize() {

    }

    @java.lang.Deprecated
    public void dailySalesAndOperationalSummaryButton(ActionEvent actionEvent)throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_G3_viewSummary.fxml");
    }

    @java.lang.Deprecated
    public void hygieneComplianceAuditButton(ActionEvent actionEvent) throws IOException {
    }

    @java.lang.Deprecated
    public void deliveryManagementButton(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_G1_View.fxml");
    }

    @java.lang.Deprecated
    public void staffAttendanceButton(ActionEvent actionEvent) throws IOException {
    }

    @java.lang.Deprecated
    public void productAvailabilityButton(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_G4_ProductAvailability.fxml");
    }

    @java.lang.Deprecated
    public void branchPromotionsButton(ActionEvent actionEvent) {
    }

    @java.lang.Deprecated
    public void shiftManagementButton(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_G5_ShiftManagement.fxml");
    }

}