package oop.iub.g14pastryshop.nonuser.Utility;

public class Alert {

    // Email validation
    public static boolean isValidEmail(String email){
        return email !=null && email.endsWith("@iub.edu.bd");
    }

    // Phone Number Validation
    public static boolean isValidPhoneNumber(String phoneNumber){
        return phoneNumber!=null && phoneNumber.length()== 11 && phoneNumber.startsWith("01") && phoneNumber.chars().allMatch(Character::isDigit);}

    // Id validation
    public static boolean isValidId(String id){
        return id!=null && id.length()==7;
    }

    // maximum character validation
    public static boolean characterLimit(String text, int maxLimit){
        return  text!=null && text.length()<=maxLimit;
    }



    public static void showWaitAlert(javafx.scene.control.Alert.AlertType type, String msg){
        javafx.scene.control.Alert a = new javafx.scene.control.Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
    public static void showAlert(javafx.scene.control.Alert.AlertType type, String msg){
        javafx.scene.control.Alert a = new javafx.scene.control.Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
