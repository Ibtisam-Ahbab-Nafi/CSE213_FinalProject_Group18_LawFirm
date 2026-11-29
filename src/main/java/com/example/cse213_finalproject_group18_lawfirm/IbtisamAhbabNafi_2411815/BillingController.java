package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class BillingController {

    private Client client;

    // Summary labels
    @FXML
    private Label totalInvoicesLabel;

    @FXML
    private Label totalBilledLabel;

    @FXML
    private Label paidAmountLabel;

    @FXML
    private Label outstandingLabel;

    @FXML
    private Label statusLabel;

    // Invoice table
    @FXML
    private TableView<ClientInvoice> invoicesTable;

    @FXML
    private TableColumn<ClientInvoice, String> invoiceIdColumn;

    @FXML
    private TableColumn<ClientInvoice, String> caseIdColumn;

    @FXML
    private TableColumn<ClientInvoice, LocalDate> issueDateColumn;

    @FXML
    private TableColumn<ClientInvoice, LocalDate> dueDateColumn;

    @FXML
    private TableColumn<ClientInvoice, BigDecimal> totalAmountColumn;

    @FXML
    private TableColumn<ClientInvoice, BigDecimal> paidAmountColumn;

    @FXML
    private TableColumn<ClientInvoice, String> invoiceStatusColumn;

    // Invoice details
    @FXML
    private TextArea invoiceDetailsArea;

    @FXML
    private Button backButton;

    private final ObservableList<ClientInvoice> invoiceList =
            FXCollections.observableArrayList();

    private static final NumberFormat CURRENCY =
            NumberFormat.getCurrencyInstance(
                    Locale.forLanguageTag("en-BD")
            );

    @FXML
    public void initialize() {

        configureTable();

        invoicesTable.setItems(invoiceList);

        invoicesTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    if (newValue != null) {

                        displayInvoiceDetails(newValue);

                    } else {

                        invoiceDetailsArea.clear();

                    }

                });

    }

    // Receive logged-in client
    public void setClient(Client client) {

        this.client = client;

        if (client == null) {

            statusLabel.setText(
                    "No client account is currently selected."
            );

            return;
        }

        loadInvoices();

    }

    // Configure invoice table
    private void configureTable() {

        invoiceIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("invoiceId")
        );

        caseIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("caseId")
        );

        issueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("issueDate")
        );

        dueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate")
        );

        totalAmountColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalAmount")
        );

        paidAmountColumn.setCellValueFactory(
                new PropertyValueFactory<>("paidAmount")
        );

        invoiceStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

    }

    // Load client invoices
    private void loadInvoices() {

        invoiceList.clear();

        invoiceDetailsArea.clear();

        if (client == null) {

            updateSummary();

            return;
        }

        try {

            List<ClientInvoice> invoices =
                    InvoiceStorage.loadForClient(
                            client.getClientId()
                    );

            invoiceList.setAll(invoices);

            updateSummary();

            statusLabel.setText(
                    "Invoice records loaded successfully."
            );

        } catch (IOException e) {

            statusLabel.setText(
                    "Unable to load invoice records."
            );

            showError(
                    "Loading Error",
                    e.getMessage()
            );

        }

    }

    // Update financial summary
    private void updateSummary() {

        int total = invoiceList.size();

        BigDecimal totalBilled = BigDecimal.ZERO;

        BigDecimal totalPaid = BigDecimal.ZERO;

        BigDecimal outstanding = BigDecimal.ZERO;

        for (ClientInvoice invoice : invoiceList) {

            if (invoice.getTotalAmount() != null) {

                totalBilled = totalBilled.add(
                        invoice.getTotalAmount()
                );

            }

            if (invoice.getPaidAmount() != null) {

                totalPaid = totalPaid.add(
                        invoice.getPaidAmount()
                );

            }

            if (invoice.getTotalAmount() != null &&
                    invoice.getPaidAmount() != null) {

                outstanding = outstanding.add(
                        invoice.getOutstandingAmount()
                );

            }

        }

        totalInvoicesLabel.setText(
                String.valueOf(total)
        );

        totalBilledLabel.setText(
                CURRENCY.format(totalBilled)
        );

        paidAmountLabel.setText(
                CURRENCY.format(totalPaid)
        );

        outstandingLabel.setText(
                CURRENCY.format(outstanding)
        );

    }

    // Display selected invoice
    private void displayInvoiceDetails(
            ClientInvoice invoice) {

        String details =

                "INVOICE DETAILS\n\n" +

                        "Invoice ID: " +
                        invoice.getInvoiceId() +

                        "\nClient ID: " +
                        invoice.getClientId() +

                        "\nCase ID: " +
                        invoice.getCaseId() +

                        "\nDescription: " +
                        invoice.getDescription() +

                        "\nIssue Date: " +
                        invoice.getIssueDate() +

                        "\nDue Date: " +
                        invoice.getDueDate() +

                        "\n\nTotal Amount: " +
                        CURRENCY.format(invoice.getTotalAmount()) +

                        "\nPaid Amount: " +
                        CURRENCY.format(invoice.getPaidAmount()) +

                        "\nOutstanding Amount: " +
                        CURRENCY.format(invoice.getOutstandingAmount()) +

                        "\n\nStatus: " +
                        invoice.getStatus() +

                        "\nPayment Date: " +
                        (invoice.getPaymentDate() == null
                                ? "Not paid"
                                : invoice.getPaymentDate()) +

                        "\nPayment Method: " +
                        (invoice.getPaymentMethod() == null
                                ? "Not recorded"
                                : invoice.getPaymentMethod());

        invoiceDetailsArea.setText(details);

    }

    // Refresh invoice history
    @FXML
    private void handleRefresh() {

        loadInvoices();

    }

    // Clear selection
    @FXML
    private void handleClearSelection() {

        invoicesTable.getSelectionModel().clearSelection();

        invoiceDetailsArea.clear();

    }

    // Return to Client Dashboard
    @FXML
    private void handleBack() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/cse213_finalproject_group18_lawfirm/Client-view.fxml"
                    )
            );

            Scene scene = new Scene(loader.load());

            ClientDashboardController controller =
                    loader.getController();

            controller.setClient(client);

            Stage stage =
                    (Stage) backButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle(
                    "Law Firm Portal - Client Dashboard"
            );

        } catch (IOException e) {

            showError(
                    "Navigation Error",
                    e.getMessage()
            );

        }

    }

    // Warning dialog
    private void showWarning(String message) {

        Alert alert =
                new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Billing & Payments");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

    // Error dialog
    private void showError(
            String title,
            String message) {

        Alert alert =
                new Alert(Alert.AlertType.ERROR);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

}