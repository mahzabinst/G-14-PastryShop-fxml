package oop.iub.g14pastryshop.Somiya;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class CakeDecoratorDashboardController {

    private void switchScene(ActionEvent event, String fxmlFile) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/" + fxmlFile));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 750, 550));
        stage.show();
    }

    @FXML public void openG1(ActionEvent e) throws IOException { switchScene(e, "U9_G1_DailyOrderCount.fxml"); }
    @FXML public void openG2(ActionEvent e) throws IOException { switchScene(e, "U9_G2_SetOrderPriority.fxml"); }
    @FXML public void openG3(ActionEvent e) throws IOException { switchScene(e, "U9_G3_ViewDesignSample.fxml"); }
    @FXML public void openG4(ActionEvent e) throws IOException { switchScene(e, "U9_G4_DecoratingProgress.fxml"); }
    @FXML public void openG5(ActionEvent e) throws IOException { switchScene(e, "U9_G5_UploadFinishedPhoto.fxml"); }
    @FXML public void openG6(ActionEvent e) throws IOException { switchScene(e, "U9_G6_GenerateBarcode.fxml"); }
    @FXML public void openG7(ActionEvent e) throws IOException { switchScene(e, "U9_G7_UpdateQueueStatus.fxml"); }
    @FXML public void openG8(ActionEvent e) throws IOException { switchScene(e, "U9_G8_CreateCatalogTemplates.fxml"); }
    @FXML public void switchToKitchenHead(ActionEvent e) throws IOException { switchScene(e, "KitchenHeadDashboard.fxml"); }
}
