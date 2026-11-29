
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


    @FXML
    private void handleLogout() {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle("Logout Confirmation");
        alert.setHeaderText("Are you sure you want to logout?");
        alert.setContentText("You will be logged out of your Client account.");

        alert.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                Stage stage = (Stage) logoutButton.getScene().getWindow();

                stage.close();

            }

        });

    }


    @FXML
    private void handleConsultation() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("Consultation-view.fxml")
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
                    getClass().getResource("MyCases-view.fxml")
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
                    getClass().getResource("MyDocuments-view.fxml")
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


