package oop.iub.g14pastryshop.deliveryDriver.controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;

import java.io.IOException;

import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class DriverDashboardViewController
{
    @javafx.fxml.FXML
    private Label deliveryDriverLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void myDeliveriesButton(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u8_G1_MyDeliveries.fxml");
    }

    @javafx.fxml.FXML
    public void shiftDeliverySummaryButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void returnFailedDeliveryButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void otpVerificationAndHandoverButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void codPaymentCollectionButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void pickupAndVerifyButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void signOutButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void reportDelayOrIssueButton(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u8_G6_ReportIssue.fxml");
    }
}