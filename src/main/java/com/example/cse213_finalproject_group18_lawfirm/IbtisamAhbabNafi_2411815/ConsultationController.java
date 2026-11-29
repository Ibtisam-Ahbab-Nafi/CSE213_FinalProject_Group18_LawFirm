package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.UUID;

public class ConsultationController {

    // Client Information
    private Client client;

    // FXML Components
    @FXML
    private ComboBox<String> practiceAreaCombo;

    @FXML
    private TextArea legalIssueArea;

    @FXML
    private ComboBox<String> lawyerCombo;

    @FXML
    private DatePicker consultationDatePicker;

    @FXML
    private ComboBox<String> timeCombo;

    @FXML
    private ComboBox<String> methodCombo;

    @FXML
    private Label statusLabel;

    @FXML
    private Button submitButton;


    // Initialize Consultation Form
    @FXML
    public void initialize() {

        // Legal Practice Areas
        practiceAreaCombo.getItems().addAll(
                "Family Law",
                "Corporate Law",
                "Criminal Law"
        );

        // Consultation Times
        timeCombo.getItems().addAll(
                "09:00 AM",
                "10:00 AM",
                "11:00 AM",
                "12:00 PM",
                "02:00 PM",
                "03:00 PM",
                "04:00 PM"
        );

        // Consultation Methods
        methodCombo.getItems().addAll(
                "Online",
                "In-person"
        );

        // Prevent selecting past dates
        consultationDatePicker.setDayCellFactory(picker ->
                new DateCell() {
                    @Override
                    public void updateItem(
                            LocalDate date,
                            boolean empty) {

                        super.updateItem(date, empty);

                        setDisable(
                                empty || date.isBefore(LocalDate.now())
                        );
                    }
                }
        );

        // Update lawyers when practice area changes
        practiceAreaCombo.setOnAction(event ->
                loadAvailableLawyers()
        );

    }


    // Receive Client Information
    public void setClient(Client client) {

        this.client = client;

    }


    // Load Sample Lawyers
    private void loadAvailableLawyers() {

        String selectedArea = practiceAreaCombo.getValue();

        lawyerCombo.getItems().clear();

        lawyerCombo.getItems().add("Any Available Lawyer");

        if (selectedArea == null) {
            return;
        }

        // Temporary sample lawyers
        switch (selectedArea) {

            case "Family Law":
                lawyerCombo.getItems().addAll(
                        "Lawyer A",
                        "Lawyer B"
                );
                break;

            case "Corporate Law":
                lawyerCombo.getItems().addAll(
                        "Lawyer C",
                        "Lawyer D"
                );
                break;

            case "Criminal Law":
                lawyerCombo.getItems().addAll(
                        "Lawyer E",
                        "Lawyer F"
                );
                break;

        }

        lawyerCombo.setValue("Any Available Lawyer");

    }


    // Submit Consultation Request

    @FXML
    private void handleSubmit() {

        String practiceArea = practiceAreaCombo.getValue();

        String legalIssue = legalIssueArea.getText().trim();

        String lawyer = lawyerCombo.getValue();

        LocalDate date = consultationDatePicker.getValue();

        String time = timeCombo.getValue();

        String method = methodCombo.getValue();

        // Validate required fields
        if (practiceArea == null ||
                legalIssue.isEmpty() ||
                lawyer == null ||
                date == null ||
                time == null ||
                method == null) {

            statusLabel.setText(
                    "Please complete all required fields."
            );

            return;
        }

        // Validate date
        if (date.isBefore(LocalDate.now())) {

            statusLabel.setText(
                    "Please select a valid consultation date."
            );

            return;
        }

        // Generate appointment ID
        String appointmentID = "APT-" +
                java.util.UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        // Create appointment object
        ClientAppointment appointment =
                new ClientAppointment(

                        appointmentID,

                        client != null
                                ? client.getClientId()
                                : -1,

                        practiceArea,

                        lawyer,

                        date,

                        time,

                        method,

                        legalIssue,

                        "Pending"
                );

        // Save appointment
        try {

            AppointmentStorage.addAppointment(appointment);

        } catch (IOException e) {

            e.printStackTrace();

            Alert error = new Alert(
                    Alert.AlertType.ERROR
            );

            error.setTitle("Submission Error");

            error.setHeaderText(
                    "Unable to save your consultation request."
            );

            error.setContentText(e.getMessage());

            error.showAndWait();

            return;
        }

        // Confirmation
        Alert alert = new Alert(
                Alert.AlertType.INFORMATION
        );

        alert.setTitle(
                "Consultation Request Submitted"
        );

        alert.setHeaderText(
                "Your appointment request has been created!"
        );

        alert.setContentText(

                "Appointment ID: " + appointmentID +

                        "\nPractice Area: " + practiceArea +

                        "\nPreferred Lawyer: " + lawyer +

                        "\nDate: " + date +

                        "\nTime: " + time +

                        "\nMethod: " + method +

                        "\n\nStatus: Pending Confirmation"
        );

        alert.showAndWait();

        statusLabel.setStyle(
                "-fx-text-fill: green; -fx-font-size: 12px;"
        );

        statusLabel.setText(
                "Request submitted successfully! ID: "
                        + appointmentID
        );

    }



    // Return to Client Dashboard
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

            Stage stage = (Stage) statusLabel.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle("Law Firm Portal - Client Dashboard");

        } catch (IOException e) {

            e.printStackTrace();

            statusLabel.setText(
                    "Unable to return to the dashboard."
            );

        }

    }

}

