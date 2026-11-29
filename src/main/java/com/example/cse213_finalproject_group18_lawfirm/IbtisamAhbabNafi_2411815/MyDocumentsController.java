package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class MyDocumentsController {

    // Client Information
    private Client client;

    // Summary Label
    @FXML
    private Label totalDocumentsLabel;

    // TableView
    @FXML
    private TableView<SharedDocument> documentsTable;

    @FXML
    private TableColumn<SharedDocument, String> documentNameColumn;

    @FXML
    private TableColumn<SharedDocument, String> caseIdColumn;

    @FXML
    private TableColumn<SharedDocument, String> documentTypeColumn;

    @FXML
    private TableColumn<SharedDocument, String> sharedByColumn;

    @FXML
    private TableColumn<SharedDocument, String> sharedDateColumn;

    // Selected Document Details
    @FXML
    private Label selectedDocumentLabel;

    @FXML
    private Label statusLabel;

    // Buttons
    @FXML
    private Button backButton;

    @FXML
    private Button downloadButton;

    // Document List
    private final ObservableList<SharedDocument> documentList =
            FXCollections.observableArrayList();


    // INITIALIZE
    @FXML
    public void initialize() {

        configureTable();

        loadSampleDocuments();

        documentsTable.setItems(documentList);

        totalDocumentsLabel.setText(
                String.valueOf(documentList.size())
        );

        // Listen for table selection
        documentsTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldDocument, selectedDocument) -> {

                    if (selectedDocument != null) {

                        displayDocumentDetails(selectedDocument);

                        downloadButton.setDisable(false);

                    } else {

                        selectedDocumentLabel.setText(
                                "Select a document to view its details."
                        );

                        downloadButton.setDisable(true);

                    }

                });

        statusLabel.setText("");

    }


    // CONFIGURE TABLE COLUMNS
    private void configureTable() {

        documentNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("documentName")
        );

        caseIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("caseId")
        );

        documentTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("documentType")
        );

        sharedByColumn.setCellValueFactory(
                new PropertyValueFactory<>("sharedBy")
        );

        sharedDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("sharedDate")
        );

    }


    // LOAD SAMPLE SHARED DOCUMENTS
    private void loadSampleDocuments() {

        documentList.clear();

        try {

            // Create a local folder for demonstration files
            Path sampleDirectory = Path.of(
                    System.getProperty("user.home"),
                    "LawFirmPortal",
                    "SharedDocuments"
            );

            Files.createDirectories(sampleDirectory);

            // Create sample document files if they don't exist
            Path noticeFile = sampleDirectory.resolve(
                    "Legal_Notice.pdf"
            );

            Path contractFile = sampleDirectory.resolve(
                    "Reviewed_Contract.pdf"
            );

            Path courtFile = sampleDirectory.resolve(
                    "Court_Order.pdf"
            );

            // These are demonstration text files with .pdf names.
            // Replace them with genuine PDF files when connecting
            // the application to the Administrator's document system.
            if (!Files.exists(noticeFile)) {
                Files.writeString(
                        noticeFile,
                        "DEMO DOCUMENT\nLegal Notice for CASE-2026-001"
                );
            }

            if (!Files.exists(contractFile)) {
                Files.writeString(
                        contractFile,
                        "DEMO DOCUMENT\nReviewed Contract for CASE-2026-002"
                );
            }

            if (!Files.exists(courtFile)) {
                Files.writeString(
                        courtFile,
                        "DEMO DOCUMENT\nCourt Order for CASE-2026-001"
                );
            }

            // Add sample records to the table
            documentList.addAll(

                    new SharedDocument(
                            "Legal_Notice.pdf",
                            "CASE-2026-001",
                            "Legal Notice",
                            "Lawyer A",
                            "10 Dec 2026",
                            noticeFile.toString()
                    ),

                    new SharedDocument(
                            "Reviewed_Contract.pdf",
                            "CASE-2026-002",
                            "Contract",
                            "Lawyer B",
                            "11 Dec 2026",
                            contractFile.toString()
                    ),

                    new SharedDocument(
                            "Court_Order.pdf",
                            "CASE-2026-001",
                            "Court Order",
                            "Law Firm Administrator",
                            "12 Dec 2026",
                            courtFile.toString()
                    )

            );

        } catch (IOException e) {

            e.printStackTrace();

            showError("Unable to load sample documents.");

        }

    }


    // DISPLAY SELECTED DOCUMENT DETAILS
    private void displayDocumentDetails(SharedDocument document) {

        selectedDocumentLabel.setText(

                "Document: " + document.getDocumentName() +
                        "\nCase ID: " + document.getCaseId() +
                        "\nDocument Type: " + document.getDocumentType() +
                        "\nShared By: " + document.getSharedBy() +
                        "\nShared Date: " + document.getSharedDate()

        );

        statusLabel.setText("");

    }


    // RECEIVE CLIENT INFORMATION
    public void setClient(Client client) {

        this.client = client;

    }


    // DOWNLOAD SELECTED DOCUMENT
    @FXML
    private void handleDownload() {

        SharedDocument selectedDocument =
                documentsTable.getSelectionModel().getSelectedItem();

        if (selectedDocument == null) {

            showError("Please select a document first.");

            return;

        }

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Save Shared Document");

        fileChooser.setInitialFileName(
                selectedDocument.getDocumentName()
        );

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "PDF Documents",
                        "*.pdf"
                )
        );

        File destination = fileChooser.showSaveDialog(
                downloadButton.getScene().getWindow()
        );

        if (destination == null) {

            return;

        }

        try {

            Path source = Path.of(
                    selectedDocument.getFilePath()
            );

            Files.copy(
                    source,
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            statusLabel.setStyle(
                    "-fx-text-fill: #159447; -fx-font-size: 11px;"
            );

            statusLabel.setText(
                    "Document downloaded successfully!"
            );

            showInformation(
                    "Download Complete",
                    "The document has been saved successfully."
            );

        } catch (IOException e) {

            e.printStackTrace();

            showError(
                    "Unable to download the selected document."
            );

        }

    }


    // BACK TO CLIENT DASHBOARD
    @FXML
    private void handleBack() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/Client-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            ClientDashboardController controller =
                    loader.getController();

            controller.setClient(client);

            Stage stage = (Stage) backButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle("Law Firm Portal - Client Dashboard");

        } catch (IOException e) {

            e.printStackTrace();

            showError("Unable to return to the Client Dashboard.");

        }

    }


    // ERROR ALERT
    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }


    // INFORMATION ALERT
    private void showInformation(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

}