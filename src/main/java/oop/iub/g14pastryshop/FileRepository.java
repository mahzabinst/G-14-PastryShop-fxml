package oop.iub.g14pastryshop;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import oop.iub.g14pastryshop.nonuser.InventoryItem;

public class FileRepository {
    private static final String FILE_PATH = "inventory_data_v2.bin";

    public static void saveStock(ArrayList<InventoryItem> items) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(items);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<InventoryItem> loadStock() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_PATH))) {
            Object obj = ois.readObject();
            if (obj instanceof ArrayList<?> list) {
                ArrayList<InventoryItem> result = new ArrayList<>();
                for (Object element : list) {
                    if (element instanceof InventoryItem item) {
                        result.add(item);
                    }
                }
                return result;
            }
        } catch (IOException | ClassNotFoundException e) {
            // First run or missing file: start with empty list
        }
        return new ArrayList<>();
    }
}