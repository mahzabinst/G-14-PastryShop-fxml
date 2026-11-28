package oop.iub.g14pastryshop;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import oop.iub.g14pastryshop.nonuser.InventoryItem;

public class FileRepository {
    private static final String FILE_PATH = "inventory_data.bin";

    public static boolean saveStock(List<InventoryItem> items) {
        File file = new File(FILE_PATH);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(items);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<InventoryItem> loadStock() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?> list) {
                ArrayList<InventoryItem> result = new ArrayList<>();
                for (Object item : list) {
                    if (item instanceof InventoryItem inv) {
                        result.add(inv);
                    }
                }
                return result;
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
}