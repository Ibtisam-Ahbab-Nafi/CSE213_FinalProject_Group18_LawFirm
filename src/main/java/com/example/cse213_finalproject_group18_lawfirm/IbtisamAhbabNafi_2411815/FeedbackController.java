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
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class FeedbackController {

    private Client client;

    // Feedback form
    @FXML
    private ComboBox<String> categoryCombo;

    @FXML
    private ComboBox<Integer> ratingCombo;

    @FXML
    private TextField subjectField;

    @FXML
    private TextArea commentsArea;

    @FXML
    private Label statusLabel;

    // Feedback history
    @FXML
    private TableView<ClientFeedback> feedbackTable;

    @FXML
    private TableColumn<ClientFeedback, String> feedbackIdColumn;

    @FXML
    private TableColumn<ClientFeedback, String> categoryColumn;

    @FXML
    private TableColumn<ClientFeedback, String> subjectColumn;

    @FXML
    private TableColumn<ClientFeedback, Integer> ratingColumn;

    @FXML
    private TableColumn<ClientFeedback, String> dateColumn;

    @FXML
    private TableColumn<ClientFeedback, String> feedbackStatusColumn;

    // Feedback details
    @FXML
    private TextArea feedbackDetailsArea;

    @FXML
    private Button submitButton;

    @FXML
    private Button backButton;

    private final ObservableList<ClientFeedback> feedbackList =
            FXCollections.observableArrayList();

    // Initialize page
    @FXML
    public void initialize() {

        // Feedback categories
        categoryCombo.setItems(
                FXCollections.observableArrayList(
                        "Legal Services",
                        "Lawyer Performance",
                        "Communication",
                        "Appointment Experience",
                        "Billing & Payments",
                        "Website Experience",
                        "General Feedback",
                        "Complaint"
                )
        );

        // Rating options
        ratingCombo.setItems(
                FXCollections.observableArrayList(
                        1, 2, 3, 4, 5
                )
        );

        configureTable();

        feedbackTable.setItems(feedbackList);

        // Display selected feedback details
        feedbackTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> {

                    if (newValue != null) {

                        displayFeedbackDetails(newValue);

                    } else {

                        feedbackDetailsArea.clear();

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

            setFormDisabled(true);

            return;
        }

        setFormDisabled(false);

        loadFeedback();

    }

    // Disable form when client is unavailable
    private void setFormDisabled(boolean disabled) {

        categoryCombo.setDisable(disabled);

        ratingCombo.setDisable(disabled);

        subjectField.setDisable(disabled);

        commentsArea.setDisable(disabled);

        submitButton.setDisable(disabled);

    }

    // Configure TableView
    private void configureTable() {

        feedbackIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedbackId")
        );

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category")
        );

        subjectColumn.setCellValueFactory(
                new PropertyValueFactory<>("subject")
        );

        ratingColumn.setCellValueFactory(
                new PropertyValueFactory<>("rating")
        );

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("submittedAtDisplay")
        );

        feedbackStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

    }

    // Load feedback history
    private void loadFeedback() {

        feedbackList.clear();

        feedbackDetailsArea.clear();

        if (client == null) {
            return;
        }

        try {

            List<ClientFeedback> records =
                    FeedbackStorage.loadForClient(
                            client.getClientId()
                    );

            feedbackList.setAll(records);

            statusLabel.setText(
                    "Feedback history loaded successfully."
            );

        } catch (IOException e) {

            showError(
                    "Loading Error",
                    e.getMessage()
            );

        }

    }

    // Submit feedback
    @FXML
    private void handleSubmit() {

        if (client == null) {

            showWarning(
                    "Please log in using a Client account."
            );

            return;
        }

        String category = categoryCombo.getValue();

        Integer rating = ratingCombo.getValue();

        String subject = subjectField.getText().trim();

        String comments = commentsArea.getText().trim();

        // Validate category
        if (category == null) {

            showWarning(
                    "Please select a feedback category."
            );

            return;
        }

        // Validate rating
        if (rating == null || rating < 1 || rating > 5) {

            showWarning(
                    "Please select a rating between 1 and 5."
            );

            return;
        }

        // Validate subject
        if (subject.isEmpty()) {

            showWarning(
                    "Please enter a feedback subject."
            );

            return;
        }

        // Validate comments
        if (comments.isEmpty()) {

            showWarning(
                    "Please write your feedback comments."
            );

            return;
        }

        // Generate feedback ID
        String feedbackID = "FDB-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        // Create feedback object
        ClientFeedback feedback =
                new ClientFeedback(

                        feedbackID,

                        client.getClientId(),

                        client.getFullName(),

                        category,

                        subject,

                        comments,

                        rating,

                        LocalDateTime.now(),

                        "Submitted"
                );

        // Save feedback
        try {

            FeedbackStorage.addFeedback(feedback);

            feedbackList.add(0, feedback);

            feedbackTable.getSelectionModel()
                    .select(feedback);

            feedbackTable.scrollTo(feedback);

            clearForm();

            statusLabel.setText(
                    "Feedback submitted successfully."
            );

            showInformation(
                    "Thank you for your feedback!",
                    "Your feedback ID is: " + feedbackID
            );

        } catch (IOException e) {

            showError(
                    "Submission Error",
                    e.getMessage()
            );

        }

    }

    // Display selected feedback
    private void displayFeedbackDetails(
            ClientFeedback feedback) {

        String details =

                "FEEDBACK DETAILS\n\n" +

                        "Feedback ID: " +
                        feedback.getFeedbackId() +

                        "\nClient: " +
                        feedback.getClientName() +

                        "\nCategory: " +
                        feedback.getCategory() +

                        "\nSubject: " +
                        feedback.getSubject() +

                        "\nRating: " +
                        feedback.getRating() + " / 5" +

                        "\nSubmitted: " +
                        feedback.getSubmittedAtDisplay() +

                        "\nStatus: " +
                        feedback.getStatus() +

                        "\n\nCOMMENTS:\n" +
                        feedback.getComments();

        feedbackDetailsArea.setText(details);

    }

    // Clear form after submission
    @FXML
    private void handleClear() {

        clearForm();

        statusLabel.setText(
                "Feedback form cleared."
        );

    }

    private void clearForm() {

        categoryCombo.getSelectionModel().clearSelection();

        ratingCombo.getSelectionModel().clearSelection();

        subjectField.clear();

        commentsArea.clear();

    }

    // Refresh feedback history
    @FXML
    private void handleRefresh() {

        loadFeedback();

    }

    // Back to Client Dashboard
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

        alert.setTitle("Feedback");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

    // Information dialog
    private void showInformation(
            String header,
            String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Feedback Submitted");

        alert.setHeaderText(header);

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