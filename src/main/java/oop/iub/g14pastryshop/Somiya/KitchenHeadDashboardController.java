package oop.iub.g14pastryshop.Somiya;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class KitchenHeadDashboardController {

    private void switchScene(ActionEvent event, String fxmlFile) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/" + fxmlFile));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 750, 550));
        stage.show();
    }

    @FXML public void openG1(ActionEvent e) throws IOException { switchScene(e, "U10_G1_LogProductionBatch.fxml"); }
    @FXML public void openG2(ActionEvent e) throws IOException { switchScene(e, "U10_G2_RecordInjuryReport.fxml"); }
    @FXML public void openG3(ActionEvent e) throws IOException { switchScene(e, "U10_G3_TrackWastage.fxml"); }
    @FXML public void openG4(ActionEvent e) throws IOException { switchScene(e, "U10_G4_AssignBakingShift.fxml"); }
    @FXML public void openG5(ActionEvent e) throws IOException { switchScene(e, "U10_G5_SafetyAudit.fxml"); }
    @FXML public void openG6(ActionEvent e) throws IOException { switchScene(e, "U10_G6_EquipmentStatus.fxml"); }
    @FXML public void openG7(ActionEvent e) throws IOException { switchScene(e, "U10_G7_ApproveEventOrders.fxml"); }
    @FXML public void openG8(ActionEvent e) throws IOException { switchScene(e, "U10_G8_KitchenSummaryReport.fxml"); }
    @FXML public void switchToCakeDecorator(ActionEvent e) throws IOException { switchScene(e, "CakeDecoratorDashboard.fxml"); }
}
