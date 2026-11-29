package oop.iub.g14pastryshop.deliveryDriver.model;

import oop.iub.g14pastryshop.branchManager.model.DeliveryAssignment;
import oop.iub.g14pastryshop.nonuser.OrderlistDummy;
import java.io.*;

public class DeliveryOrderRepository {
    private static final String FILE_NAME = "deliveries_data.bin";

    private static DeliveryOrder[] orders = loadOrders();
    private static DeliveryOrder[] loadOrders() {

        File file = new File(FILE_NAME);
        if (!file.exists() || file.length() == 0) {
            DeliveryAssignment[] dummyOrders = OrderlistDummy.getOrders();
            orders = new DeliveryOrder[dummyOrders.length];
            for (int i = 0; i < dummyOrders.length; i++) {
                orders[i] = new DeliveryOrder(dummyOrders[i]);
            }
            saveOrders();
            return orders;
        }
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            return (DeliveryOrder[]) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new DeliveryOrder[0];
        }
    }

    public static DeliveryOrder[] getAllOrders() {
        return orders;
    }

    public static DeliveryOrder findOrder(String orderId) {
        for (DeliveryOrder order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    public static boolean submitDelayReport(
            String orderId, String reason, String remarks) {DeliveryOrder order = findOrder(orderId);
        if (order == null) {
            return false;
        }
        order.reportDelay(reason, remarks);
        return saveOrders();
    }

    public static boolean saveOrders() {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(orders);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static DeliveryOrder[] getDelayedOrders() {
        DeliveryOrder[] delayedOrders = new DeliveryOrder[0];
        for (DeliveryOrder order : orders) {
            if ("Delayed".equals(order.getDeliveryStatus())) {
                DeliveryOrder[] temp = new DeliveryOrder[delayedOrders.length + 1];
                for (int i = 0; i < delayedOrders.length; i++) {
                    temp[i] = delayedOrders[i];
                }
                temp[temp.length - 1] = order;
                delayedOrders = temp;
            }
        }
        return delayedOrders;
    }
}