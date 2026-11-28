package oop.iub.g14pastryshop.Somiya;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.CakeDecoratingTask;
import oop.iub.g14pastryshop.nonuser.cakeDecorator.DecoratorFileManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class U9_G3_ViewDesignSampleController {
    @FXML private ComboBox<String> orderCombo;
    @FXML private Label orderDetailsLabel;
    @FXML private ImageView sampleImageView;

    private ArrayList<CakeDecoratingTask> tasks;

    @FXML
    public void initialize() {
        tasks = DecoratorFileManager.loadTasks();
        for (CakeDecoratingTask t : tasks) {
            orderCombo.getItems().add(t.getTaskId() + " - " + t.getOrderId());
        }
    }

    @FXML
    public void handleLoadImage() {
        String selected = orderCombo.getValue();
        if (selected == null) {
            orderDetailsLabel.setText("Please select an Order ID first!");
            return;
        }
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg"));
        File file = fc.showOpenDialog(null);
        if (file != null) {
            sampleImageView.setImage(new Image(file.toURI().toString()));
            orderDetailsLabel.setText("Loaded Sample Design for: " + selected + " (" + file.getName() + ")");
        }
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
