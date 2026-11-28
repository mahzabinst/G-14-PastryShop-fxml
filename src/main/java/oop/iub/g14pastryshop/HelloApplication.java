package oop.iub.g14pastryshop;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    public HelloApplication() {
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("cashier-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 620);
        stage.setTitle("Cashier View");
        stage.setScene(scene);
        stage.show();
    }
}