
package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import java.io.IOException;

public class ClientDashboardController {

    // Client Information
    private Client client;

    // Welcome Label
    @FXML
    private Label welcomeLabel;

    // Sidebar Buttons
    @FXML
    private Button dashboardButton;

    @FXML
    private Button consultationButton;

    @FXML
    private Button casesButton;

    @FXML
    private Button documentsButton;

    @FXML
    private Button appointmentsButton;

    @FXML
    private Button messagesButton;

    @FXML
    private Button billingButton;

    @FXML
    private Button feedbackButton;

    @FXML
    private Button logoutButton;


    // Initialize Dashboard
    @FXML
    public void initialize() {

        welcomeLabel.setText("Welcome, Client!");

    }


    // Receive Client Information
    public void setClient(Client client) {

        this.client = client;

        if (client != null) {

            welcomeLabel.setText(
                    "Welcome, " + client.getFullName() + "!"
            );

        }

    }


    @FXML
    private void handleDashboard() {

        if (client != null) {

            welcomeLabel.setText(
                    "Welcome, " + client.getFullName() + "!"
            );

        } else {

            welcomeLabel.setText("Welcome, Client!");

        }

    }



    // These sections are listed in the sidebar, but dedicated screens
    // are not included in the current project yet.
    @FXML
    private void handleAppointments() {
        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/cse213_finalproject_group18_lawfirm/Appointment-view.fxml"
                    )
            );

            Scene scene = new Scene(loader.load());

            AppointmentController controller =
                    loader.getController();

            // Pass logged-in client information
            controller.setClient(client);

            Stage stage =
                    (Stage) appointmentsButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle(
                    "Law Firm Portal - Appointments"
            );

        } catch (IOException e) {

            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Navigation Error");

            alert.setHeaderText("Unable to open Appointments");

            alert.setContentText(e.getMessage());

            alert.showAndWait();

        }
    }


    @FXML
    private void handleMessages() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/cse213_finalproject_group18_lawfirm/Messages-view.fxml"
                    )
            );

            Scene scene = new Scene(loader.load());

            MessagesController controller =
                    loader.getController();

            // Pass logged-in client information
            controller.setClient(client);

            Stage stage =
                    (Stage) messagesButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle(
                    "Law Firm Portal - Messages"
            );

        } catch (IOException e) {

            e.printStackTrace();

            Alert alert = new Alert(
                    Alert.AlertType.ERROR
            );

            alert.setTitle("Navigation Error");

            alert.setHeaderText(
                    "Unable to open Messages"
            );

            alert.setContentText(e.getMessage());

            alert.showAndWait();

        }

    }

    @FXML
    private void handleBilling() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/cse213_finalproject_group18_lawfirm/Billing-view.fxml"
                    )
            );

            Scene scene = new Scene(loader.load());

            BillingController controller =
                    loader.getController();

            // Pass logged-in client information
            controller.setClient(client);

            Stage stage =
                    (Stage) billingButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle(
                    "Law Firm Portal - Billing & Payments"
            );

        } catch (IOException e) {

            e.printStackTrace();

            Alert alert = new Alert(
                    Alert.AlertType.ERROR
            );

            alert.setTitle("Navigation Error");

            alert.setHeaderText(
                    "Unable to open Billing & Payments"
            );

            alert.setContentText(e.getMessage());

            alert.showAndWait();

        }

    }

    @FXML
    private void handleFeedback() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/cse213_finalproject_group18_lawfirm/Feedback-view.fxml"
                    )
            );

            Scene scene = new Scene(loader.load());

            FeedbackController controller =
                    loader.getController();

            // Pass logged-in client information
            controller.setClient(client);

            Stage stage =
                    (Stage) feedbackButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle(
                    "Law Firm Portal - Feedback"
            );

        } catch (IOException e) {

            e.printStackTrace();

            Alert alert = new Alert(
                    Alert.AlertType.ERROR
            );

            alert.setTitle("Navigation Error");

            alert.setHeaderText(
                    "Unable to open Feedback"
            );

            alert.setContentText(e.getMessage());

            alert.showAndWait();

        }

    }

    private void showUnavailableSection(String sectionName) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(sectionName);
        alert.setHeaderText(sectionName + " is not available yet");
        alert.setContentText("This section is present in the sidebar, but its page has not been implemented in the current project.");
        alert.showAndWait();
    }

    @FXML
    private void handleLogout() {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Logout Confirmation");

        alert.setHeaderText(
                "Are you sure you want to logout?"
        );

        alert.setContentText(
                "You will return to the Client Login page."
        );

        alert.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                try {

                    FXMLLoader loader = new FXMLLoader(
                            getClass().getResource(
                                    "/com/example/cse213_finalproject_group18_lawfirm/LoginView.fxml"
                            )
                    );

                    Scene scene = new Scene(loader.load());

                    Stage stage =
                            (Stage) logoutButton.getScene().getWindow();

                    stage.setScene(scene);

                    stage.setTitle(
                            "Law Firm Portal - Client Login"
                    );

                    stage.centerOnScreen();

                } catch (IOException e) {

                    e.printStackTrace();

                    Alert error = new Alert(
                            Alert.AlertType.ERROR
                    );

                    error.setTitle("Logout Error");

                    error.setHeaderText(
                            "Unable to return to Login"
                    );

                    error.setContentText(e.getMessage());

                    error.showAndWait();

                }

            }

        });

    }

    @FXML
    private void handleConsultation() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/Consultation-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            ConsultationController controller =
                    loader.getController();

            // Pass Client information to Consultation page
            controller.setClient(client);

            Stage stage = (Stage) consultationButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle("Law Firm Portal - Request Consultation");

        } catch (IOException e) {

            e.printStackTrace();

        }

    }


    @FXML
    private void handleMyCases() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/MyCases-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            MyCasesController controller =
                    loader.getController();

            controller.setClient(client);

            Stage stage = (Stage) casesButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle("Law Firm Portal - My Cases");

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

    @FXML
    private void handleMyDocuments() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/MyDocuments-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            MyDocumentsController controller =
                    loader.getController();

            // Pass Client information
            controller.setClient(client);

            Stage stage = (Stage) documentsButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle("Law Firm Portal - My Documents");

        } catch (IOException e) {

            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setContentText(
                    "Unable to open My Documents."
            );

            alert.showAndWait();

        }

    }

}


