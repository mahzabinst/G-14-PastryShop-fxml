package oop.iub.g14pastryshop.nonuser.cakeDecorator;

import java.io.*;
import java.util.ArrayList;

public class DecoratorFileManager {
    private static final String FILE_NAME = "cake_decorator_data.bin";

    public static void saveTasks(ArrayList<CakeDecoratingTask> taskList) {
        try {
            FileOutputStream fos = new FileOutputStream(FILE_NAME);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(taskList);
            oos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<CakeDecoratingTask> loadTasks() {
        ArrayList<CakeDecoratingTask> taskList = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return taskList;
        }
        try {
            FileInputStream fis = new FileInputStream(FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            taskList = (ArrayList<CakeDecoratingTask>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return taskList;
    }
}
