package oop.iub.g14pastryshop;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import oop.iub.g14pastryshop.user.AdvanceCakeBill;
import oop.iub.g14pastryshop.user.CancelledSalesOrder;
import oop.iub.g14pastryshop.user.CashierTransaction;
import oop.iub.g14pastryshop.user.CounterSaleBill;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CashierController {

    private static final String CASHIER_TRANSACTIONS_FILE = "data/cashier_transactions.dat";

    @FXML
    private ComboBox<String> transactionTypeComboBox;

    @FXML
    private TextField orderIdTextField;

    @FXML
    private TextField customerNameTextField;

    @FXML
    private TextField baseAmountTextField;

    @FXML
    private TextField advanceTextField;

    @FXML
    private ComboBox<String> filtertransactionTypeComboBox;

    @FXML
    private TableView<CashierTransaction> transactionTableView;

    @FXML
    private TableColumn<CashierTransaction, String> typeCol;

    @FXML
    private TableColumn<CashierTransaction, String> orderIdCol;

    @FXML
    private TableColumn<CashierTransaction, String> customerCol;

    @FXML
    private TableColumn<CashierTransaction, Double> amtCol;

    private final List<CashierTransaction> allTransactions = new ArrayList<>();
    private final ObservableList<CashierTransaction> displayedTransactions = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        transactionTypeComboBox.setItems(FXCollections.observableArrayList(
                "CounterSaleBill",
                "AdvanceCakeBill",
                "CancelledSalesOrder"
        ));

        filtertransactionTypeComboBox.setItems(FXCollections.observableArrayList(
                "All",
                "CounterSaleBill",
                "AdvanceCakeBill",
                "CancelledSalesOrder"
        ));
        filtertransactionTypeComboBox.setValue("All");
        filtertransactionTypeComboBox.setOnAction(e -> handleFilterTransactions());

        typeCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue() == null ? "" : cellData.getValue().getClass().getSimpleName()
                ));

        orderIdCol.setCellValueFactory(cellData -> {
            CashierTransaction tx = cellData.getValue();
            if (tx == null) {
                return new SimpleStringProperty("");
            }
            if (tx instanceof CounterSaleBill) {
                return new SimpleStringProperty(((CounterSaleBill) tx).getReceiptId());
            } else if (tx instanceof AdvanceCakeBill) {
                return new SimpleStringProperty(((AdvanceCakeBill) tx).getCakeOrderId());
            } else if (tx instanceof CancelledSalesOrder) {
                return new SimpleStringProperty(((CancelledSalesOrder) tx).getCancelOrderId());
            }
            return new SimpleStringProperty(tx.getTransactionId());
        });

        customerCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue() == null ? "" : cellData.getValue().getCustomerName()
                ));

        amtCol.setCellValueFactory(cellData ->
                new SimpleDoubleProperty(
                        cellData.getValue() == null ? 0.0 : cellData.getValue().calculateFinalPayable()
                ).asObject());

        transactionTableView.setItems(displayedTransactions);

        loadSavedTransactions();
        handleFilterTransactions();
    }

    private void loadSavedTransactions() {
        allTransactions.clear();
        File file = new File(CASHIER_TRANSACTIONS_FILE);
        if (!file.exists() || file.length() == 0) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?> list) {
                for (Object item : list) {
                    if (item instanceof CashierTransaction tx) {
                        allTransactions.add(tx);
                    }
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void saveTransactionsToFile(List<CashierTransaction> transactions) throws IOException {
        File file = new File(CASHIER_TRANSACTIONS_FILE);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        ArrayList<CashierTransaction> listToSave =
                (transactions != null) ? new ArrayList<>(transactions) : new ArrayList<>();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(listToSave);
            oos.flush();
        }
    }

    @FXML
    private void handleAddAndSave() {
        String type = transactionTypeComboBox.getValue();
        String orderId = orderIdTextField == null || orderIdTextField.getText() == null
                ? "" : orderIdTextField.getText().trim();
        String customerName = customerNameTextField == null || customerNameTextField.getText() == null
                ? "" : customerNameTextField.getText().trim();
        String baseAmtStr = baseAmountTextField == null || baseAmountTextField.getText() == null
                ? "" : baseAmountTextField.getText().trim();
        String advanceStr = advanceTextField == null || advanceTextField.getText() == null
                ? "" : advanceTextField.getText().trim();

        if (type == null || type.isBlank() || orderId.isEmpty() || customerName.isEmpty() || baseAmtStr.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Missing Input",
                    "Please fill in Type, Order ID, Customer Name, and Base Amount.");
            return;
        }

        double baseAmount;
        double advance = 0.0;
        try {
            baseAmount = Double.parseDouble(baseAmtStr);
            if (!advanceStr.isEmpty()) {
                advance = Double.parseDouble(advanceStr);
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Invalid Number",
                    "Base Amount and Advance must be valid numbers.");
            return;
        }

        if (baseAmount < 0 || advance < 0) {
            showAlert(Alert.AlertType.WARNING, "Invalid Amount",
                    "Base Amount and Advance cannot be negative.");
            return;
        }

        CashierTransaction transaction;
        String cashierId = "CASH-01";

        switch (type) {
            case "CounterSaleBill":
                transaction = new CounterSaleBill(orderId, cashierId, customerName, baseAmount, orderId, false, "Cash");
                break;
            case "AdvanceCakeBill":
                transaction = new AdvanceCakeBill(orderId, cashierId, customerName, baseAmount, orderId, advance, LocalDate.now().plusDays(3));
                break;
            case "CancelledSalesOrder":
                double refund = advance > 0 ? advance : baseAmount;
                transaction = new CancelledSalesOrder(orderId, cashierId, customerName, baseAmount, orderId, "Cancelled at counter", refund);
                break;
            default:
                showAlert(Alert.AlertType.WARNING, "Invalid Type", "Unsupported transaction type selected.");
                return;
        }

        allTransactions.add(transaction);
        try {
            saveTransactionsToFile(allTransactions);
        } catch (IOException e) {
            e.printStackTrace();
            allTransactions.remove(transaction);
            showAlert(Alert.AlertType.ERROR, "Save Error", "Could not save transaction to file.");
            return;
        }

        handleFilterTransactions();
        handleClearFields();
    }

    @FXML
    private void handleFilterTransactions() {
        String selectedType = filtertransactionTypeComboBox.getValue();
        if (selectedType == null || selectedType.equals("All")) {
            displayedTransactions.setAll(allTransactions);
            return;
        }

        List<CashierTransaction> filtered = new ArrayList<>();
        for (CashierTransaction tx : allTransactions) {
            if (tx != null && tx.getClass().getSimpleName().equals(selectedType)) {
                filtered.add(tx);
            }
        }
        displayedTransactions.setAll(filtered);
    }

    @FXML
    private void handleClearFields() {
        if (transactionTypeComboBox != null) {
            transactionTypeComboBox.getSelectionModel().clearSelection();
        }
        if (orderIdTextField != null) {
            orderIdTextField.clear();
        }
        if (customerNameTextField != null) {
            customerNameTextField.clear();
        }
        if (baseAmountTextField != null) {
            baseAmountTextField.clear();
        }
        if (advanceTextField != null) {
            advanceTextField.clear();
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}