package oop.iub.g14pastryshop.nonuser.kitchenHead;
 import java.io.*;
 import java.util.ArrayList;

public class KitchenFileManager {
    private static final String FILE_NAME = "kitchen_head_data.bin";

    public static void saveLogs(ArrayList<KitchenLogActivity> logList) {
        try {
            FileOutputStream fos = new FileOutputStream(FILE_NAME);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(logList);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
}
    @SuppressWarnings("unchecked")
    public static ArrayList<KitchenLogActivity> loadLogs() {
        ArrayList<KitchenLogActivity> logList = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return logList;
        }
        try {
            FileInputStream fis = new FileInputStream(FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            logList = (ArrayList<KitchenLogActivity>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return logList;
    }
}
