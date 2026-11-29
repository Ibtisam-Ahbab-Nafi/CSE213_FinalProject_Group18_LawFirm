package com.example.cse213_finalproject_group18_lawfirm.NabilaBashar_2310973;

import com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815.Client;
import com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815.ClientDashboardController;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginViewController {

    @FXML
    private TextField userIdTF;

    @FXML
    private TextField phoneTf;

    @FXML
    private TextField emailTF;

    @FXML
    private PasswordField passwordPF;

    @FXML
    private TextField employeeLoginTF;

    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {

        statusLabel.setText(
                "Enter your client details to continue."
        );

    }

    @FXML
    public void loginButtonOA(ActionEvent actionEvent) {

        String idText = userIdTF.getText().trim();

        String fullName = employeeLoginTF.getText().trim();

        String email = emailTF.getText().trim();

        String phone = phoneTf.getText().trim();

        String password = passwordPF.getText();

        if (idText.isEmpty() || fullName.isEmpty()
                || email.isEmpty() || phone.isEmpty()
                || password.isEmpty()) {

            showWarning("Please complete all fields.");

            return;
        }

        int clientId;

        try {

            clientId = Integer.parseInt(idText);

            if (clientId <= 0) {

                showWarning("Client ID must be positive.");

                return;
            }

        } catch (NumberFormatException e) {

            showWarning("Client ID must contain numbers only.");

            return;
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            showWarning("Please enter a valid email address.");

            return;
        }

        Client client = new Client(
                clientId,
                fullName,
                email,
                phone,
                ""
        );

        openClientDashboard(client);

    }

    private void openClientDashboard(Client client) {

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
                    (Stage) userIdTF.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle(
                    "Law Firm Portal - Client Dashboard"
            );

            stage.centerOnScreen();

        } catch (IOException e) {

            e.printStackTrace();

            showError(
                    "Login Error",
                    "Unable to open Client Dashboard."
            );

        }

    }

    private void showWarning(String message) {

        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Client Login");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

    private void showError(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

}