module oop.iub.g14pastryshop {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;


    opens oop.iub.g14pastryshop to javafx.fxml;
    exports oop.iub.g14pastryshop;
    exports oop.iub.g14pastryshop.branchManager.controller;
    opens oop.iub.g14pastryshop.branchManager.controller to javafx.fxml;
    opens oop.iub.g14pastryshop.nonuser.model to javafx.base;
    opens oop.iub.g14pastryshop.nonuser to javafx.base;
    opens oop.iub.g14pastryshop.branchManager.model to javafx.base;
    opens oop.iub.g14pastryshop.deliveryDriver.controller to javafx.fxml;
    opens oop.iub.g14pastryshop.deliveryDriver.model to javafx.base;
}