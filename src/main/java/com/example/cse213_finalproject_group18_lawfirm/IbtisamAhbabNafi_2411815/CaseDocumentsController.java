package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.Set;
import java.util.UUID;

public class CaseDocumentsController {

    // FXML components
    @FXML private Label selectedCaseLabel;
    @FXML private Label selectedFileLabel;
    @FXML private Label statusLabel;

    @FXML private TableView<DocumentRecord> documentsTable;

    @FXML private TableColumn<DocumentRecord, String> fileNameColumn;
    @FXML private TableColumn<DocumentRecord, String> documentTypeColumn;
    @FXML private TableColumn<DocumentRecord, String> uploadDateColumn;
    @FXML private TableColumn<DocumentRecord, String> uploadStatusColumn;

    @FXML private TextField documentTitleField;
    @FXML private ComboBox<String> documentTypeCombo;

    @FXML private Button chooseFileButton;
    @FXML private Button uploadButton;
    @FXML private Button backButton;

    // Selected file
    private File selectedFile;

    // Selected case information
    private String caseId;
    private String caseTitle;

    // Allowed document formats
    private static final Set<String> ALLOWED_EXTENSIONS =
            Set.of("pdf", "doc", "docx", "jpg", "jpeg", "png");

    // Maximum file size: 10 MB (prototype setting)
    private static final long MAX_FILE_SIZE =
            10 * 1024 * 1024;

    // Table data
    private final ObservableList<DocumentRecord> documentList =
            FXCollections.observableArrayList();


    // INITIALIZE
    @FXML
    public void initialize() {

        // Document types
        documentTypeCombo.setItems(
                FXCollections.observableArrayList(
                        "Identification",
                        "Certificate",
                        "Legal Document",
                        "Financial Document",
                        "Evidence",
                        "Other"
                )
        );

        // Connect table columns with DocumentRecord properties
        fileNameColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getFileName())
        );

        documentTypeColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getDocumentType())
        );

        uploadDateColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getUploadDate())
        );

        uploadStatusColumn.setCellValueFactory(
                data -> new SimpleStringProperty(data.getValue().getStatus())
        );

        documentsTable.setItems(documentList);

        selectedCaseLabel.setText("No case selected");

        statusLabel.setText("");
    }


    // RECEIVE SELECTED CASE INFORMATION
    public void setCaseDetails(String caseId, String caseTitle) {

        this.caseId = caseId;
        this.caseTitle = caseTitle;

        selectedCaseLabel.setText(
                caseId + " - " + caseTitle
        );

        documentList.clear();

        // Existing documents will be loaded from the database
        // when database integration is implemented.
    }


    // CHOOSE FILE
    @FXML
    private void handleChooseFile(ActionEvent event) {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Select Legal Document");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Supported Documents",
                        "*.pdf", "*.doc", "*.docx",
                        "*.jpg", "*.jpeg", "*.png"
                )
        );

        File file = fileChooser.showOpenDialog(
                chooseFileButton.getScene().getWindow()
        );

        if (file != null) {

            selectedFile = file;

            selectedFileLabel.setText(file.getName());

            statusLabel.setText("");

        }
    }


    // UPLOAD DOCUMENT
    @FXML
    private void handleUpload(ActionEvent event) {

        // Check selected case
        if (caseId == null || caseId.isBlank()) {

            showError("Please select a legal case first.");

            return;
        }

        // Check selected file
        if (selectedFile == null) {

            showError("Please choose a document to upload.");

            return;
        }

        // Check document title
        String title = documentTitleField.getText().trim();

        if (title.isEmpty()) {

            showError("Please enter the document title.");

            return;
        }

        // Check document type
        String documentType = documentTypeCombo.getValue();

        if (documentType == null) {

            showError("Please select a document type.");

            return;
        }

        try {

            // Validate file existence
            if (!selectedFile.exists() || !selectedFile.isFile()) {

                showError("The selected file does not exist.");

                return;
            }

            // Validate extension
            String extension = getFileExtension(selectedFile);

            if (!ALLOWED_EXTENSIONS.contains(extension)) {

                showError("Unsupported file format.");

                return;
            }

            // Validate file size
            long fileSize = Files.size(selectedFile.toPath());

            if (fileSize > MAX_FILE_SIZE) {

                showError("File size must not exceed 10 MB.");

                return;
            }

            // Create case-specific storage directory
            String safeCaseId = caseId.replaceAll(
                    "[^a-zA-Z0-9_-]", "_"
            );

            Path storageDirectory = Path.of(
                    System.getProperty("user.home"),
                    "LawFirmPortal",
                    "Documents",
                    safeCaseId
            );

            Files.createDirectories(storageDirectory);

            // Generate a unique stored filename
            String storedFileName =
                    UUID.randomUUID() + "." + extension;

            Path destination = storageDirectory.resolve(
                    storedFileName
            );

            // Copy file to application storage
            Files.copy(
                    selectedFile.toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            // Create document record
            DocumentRecord record = new DocumentRecord(
                    title,
                    documentType,
                    LocalDate.now().toString(),
                    "Uploaded",
                    destination.toString()
            );

            // Add record to table
            documentList.add(record);

            // Show success message
            statusLabel.setStyle(
                    "-fx-text-fill: #159447; -fx-font-size: 11px;"
            );

            statusLabel.setText(
                    "Document uploaded successfully!"
            );

            // Clear form
            documentTitleField.clear();

            documentTypeCombo.getSelectionModel().clearSelection();

            selectedFile = null;

            selectedFileLabel.setText("No file selected");

            showInformation(
                    "Document Uploaded",
                    "Your document has been successfully uploaded!"
            );

        } catch (IOException e) {

            e.printStackTrace();

            showError(
                    "Unable to upload document: " + e.getMessage()
            );

        }
    }


    // GET FILE EXTENSION
    private String getFileExtension(File file) {

        String name = file.getName();

        int index = name.lastIndexOf('.');

        if (index == -1) {
            return "";
        }

        return name.substring(index + 1).toLowerCase();
    }


    // BACK TO MY CASES
    @FXML
    private void handleBack(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/MyCases-view.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();

            stage.setScene(new Scene(root));

            stage.setTitle("Law Firm Portal - My Cases");

            stage.show();

        } catch (IOException e) {

            e.printStackTrace();

            showError(
                    "Unable to return to My Cases. Check the FXML file path."
            );

        }
    }


    // ERROR ALERT
    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Upload Error");

        alert.setHeaderText("Document Upload Failed");

        alert.setContentText(message);

        alert.showAndWait();
    }


    // SUCCESS / INFORMATION ALERT
    private void showInformation(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }


    // DOCUMENT RECORD MODEL
    public static class DocumentRecord {

        private final String fileName;
        private final String documentType;
        private final String uploadDate;
        private final String status;
        private final String filePath;

        public DocumentRecord(
                String fileName,
                String documentType,
                String uploadDate,
                String status,
                String filePath
        ) {

            this.fileName = fileName;
            this.documentType = documentType;
            this.uploadDate = uploadDate;
            this.status = status;
            this.filePath = filePath;
        }

        public String getFileName() {
            return fileName;
        }

        public String getDocumentType() {
            return documentType;
        }

        public String getUploadDate() {
            return uploadDate;
        }

        public String getStatus() {
            return status;
        }

        public String getFilePath() {
            return filePath;
        }
    }
}