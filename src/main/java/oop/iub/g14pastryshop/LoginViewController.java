package oop.iub.g14pastryshop;

import javafx.event.ActionEvent;

import static oop.iub.g14pastryshop.nonuser.Utility.Navigation.navigate;

public class LoginViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void branchManagerButton(ActionEvent actionEvent) throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u7_dashboardView.fxml");
    }

    @javafx.fxml.FXML
    public void inHouseDeliveryDriverButton(ActionEvent actionEvent)throws IOException {
        navigate(actionEvent, "/oop/iub/g14pastryshop/nabilah/u8_dashboardView.fxml");

    }
}