package oop.iub.g14pastryshop;

import oop.iub.g14pastryshop.nonuser.InventoryItem;
import oop.iub.g14pastryshop.user.CashierTransaction;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class FileRepository {
    private static final String FILE_PATH = "inventory_data_v2.bin";
    private static final String CASHIER_TRANSACTIONS_FILE = "data/cashier_transactions.dat";

    public static void saveStock(ArrayList<InventoryItem> items) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {
            oos.writeObject(items);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveCashierTransactions(List<CashierTransaction> transactions) throws IOException {
        File file = new File(CASHIER_TRANSACTIONS_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(transactions != null ? new ArrayList<>(transactions) : new ArrayList<>());
        }
    }

    @SuppressWarnings("unchecked")
    public List<CashierTransaction> loadCashierTransactions() throws IOException, ClassNotFoundException {
        File file = new File(CASHIER_TRANSACTIONS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            List<CashierTransaction> result = new ArrayList<>();
            if (obj instanceof List<?> list) {
                for (Object item : list) {
                    if (item instanceof CashierTransaction tx) {
                        result.add(tx);
                    }
                }
            }
            return result;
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