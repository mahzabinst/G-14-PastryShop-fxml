module oop.iub.g14pastryshop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens oop.iub.g14pastryshop to javafx.fxml;
    exports oop.iub.g14pastryshop;

    opens oop.iub.g14pastryshop.Controller to javafx.fxml;
    // Opened packages to javafx.base so TableView PropertyValueFactory can access getter methods

    opens oop.iub.g14pastryshop.nonuser.kitchenHead to javafx.base;
    opens oop.iub.g14pastryshop.nonuser.cakeDecorator to javafx.base;
    opens oop.iub.g14pastryshop.Somiya to javafx.fxml, javafx.base;

}