package oop.iub.g14pastryshop;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.awt.event.ActionEvent;

public class HelloController {

    @FXML
    private DatePicker activitydate;
    @FXML
    private TableView kitchentableview;
    @FXML
    private TableColumn logidColum;
    @FXML
    private TextField logidtextfield;
    @FXML
    private TableColumn quantityColum;
    @FXML
    private ComboBox logtypecombobox;
    @FXML
    private Label summerylabel;
    @FXML
    private TextField quantitytextfield;
    @FXML
    private TableColumn staffnameColum;
    @FXML
    private TableColumn activitydateColumn;
    @FXML
    private TextField staffnametextfield;

    @FXML
    protected void onHelloButtonClick() {

    }

    @FXML
    public void addlogonaction(ActionEvent actionEvent) {
    }
}
