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

public class U9_G5_UploadFinishedPhotoController {
    @FXML private ComboBox<String> taskCombo;
    @FXML private Label photoStatusLabel;
    @FXML private ImageView finishedCakeView;

    private ArrayList<CakeDecoratingTask> tasks;

    @FXML
    public void initialize() {
        tasks = DecoratorFileManager.loadTasks();
        for (CakeDecoratingTask t : tasks) {
            taskCombo.getItems().add(t.getTaskId());
        }
    }

    @FXML
    public void handleUploadPhoto() {
        String id = taskCombo.getValue();
        if (id == null) {
            photoStatusLabel.setText("Please select a Task ID first!");
            return;
        }
        FileChooser fc = new FileChooser();
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Cake Images", "*.png", "*.jpg", "*.jpeg"));
        File file = fc.showOpenDialog(null);
        if (file != null) {
            finishedCakeView.setImage(new Image(file.toURI().toString()));
            for (CakeDecoratingTask t : tasks) {
                if (t.getTaskId().equals(id)) {
                    t.setStatus("Photo Uploaded (" + file.getName() + ")");
                    break;
                }
            }
            DecoratorFileManager.saveTasks(tasks);
            photoStatusLabel.setText("Attached photo '" + file.getName() + "' to Task " + id + " & saved!");
        }
    }

    @FXML
    public void goBack(ActionEvent e) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/oop/iub/g14pastryshop/Somiya/CakeDecoratorDashboard.fxml"));
        Stage stage = (Stage) ((Node) e.getSource()).getScene().getWindow();
        stage.setScene(new Scene(loader.load(), 650, 550));
    }
}
