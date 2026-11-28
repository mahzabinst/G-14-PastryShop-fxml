package oop.iub.g14pastryshop.nonuser.Utility;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class Navigation {
    public static void navigate(ActionEvent actionEvent, String fxml) throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Navigation.class.getResource(fxml));

            if (fxmlLoader.getLocation() == null) {
                System.err.println("FXML not found: " + fxml);
                return;
            }

            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void newStage(ActionEvent actionEvent, String fxml) throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Navigation.class.getResource(fxml));
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}