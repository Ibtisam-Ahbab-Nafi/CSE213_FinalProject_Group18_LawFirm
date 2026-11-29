package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class AppointmentController {

    private Client client;

    // Summary labels
    @FXML
    private Label totalAppointmentsLabel;

    @FXML
    private Label pendingLabel;

    @FXML
    private Label confirmedLabel;

    @FXML
    private Label cancelledLabel;

    @FXML
    private Label statusLabel;

    // Appointment table
    @FXML
    private TableView<ClientAppointment> appointmentsTable;

    @FXML
    private TableColumn<ClientAppointment, String> appointmentIdColumn;

    @FXML
    private TableColumn<ClientAppointment, String> practiceAreaColumn;

    @FXML
    private TableColumn<ClientAppointment, String> lawyerColumn;

    @FXML
    private TableColumn<ClientAppointment, LocalDate> dateColumn;

    @FXML
    private TableColumn<ClientAppointment, String> timeColumn;

    @FXML
    private TableColumn<ClientAppointment, String> methodColumn;

    @FXML
    private TableColumn<ClientAppointment, String> statusColumn;

    // Observable list
    private final ObservableList<ClientAppointment> appointmentList =
            FXCollections.observableArrayList();

    @FXML
    private Button backButton;

    // Initialize page
    @FXML
    public void initialize() {

        configureTable();

        appointmentsTable.setItems(appointmentList);

    }

    // Receive logged-in client
    public void setClient(Client client) {

        this.client = client;

        loadAppointments();

    }

    // Configure TableView columns
    private void configureTable() {

        appointmentIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("appointmentId"));

        practiceAreaColumn.setCellValueFactory(
                new PropertyValueFactory<>("practiceArea"));

        lawyerColumn.setCellValueFactory(
                new PropertyValueFactory<>("lawyer"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("appointmentDate"));

        timeColumn.setCellValueFactory(
                new PropertyValueFactory<>("appointmentTime"));

        methodColumn.setCellValueFactory(
                new PropertyValueFactory<>("method"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

    }

    // Load appointments for current client
    private void loadAppointments() {

        appointmentList.clear();

        if (client == null) {

            updateSummary();

            statusLabel.setText(
                    "No client account is currently selected."
            );

            return;
        }

        try {

            List<ClientAppointment> allAppointments =
                    AppointmentStorage.loadAll();

            for (ClientAppointment appointment : allAppointments) {

                if (appointment.getClientId() == client.getClientId()) {

                    appointmentList.add(appointment);

                }
            }

            updateSummary();

            statusLabel.setText(
                    "Appointment records loaded successfully."
            );

        } catch (IOException e) {

            statusLabel.setText(
                    "Unable to load appointment records."
            );

            showError("Loading Error", e.getMessage());

        }

    }

    // Update summary statistics
    private void updateSummary() {

        int total = appointmentList.size();

        long pending = appointmentList.stream()
                .filter(a -> "Pending".equals(a.getStatus()))
                .count();

        long confirmed = appointmentList.stream()
                .filter(a -> "Confirmed".equals(a.getStatus()))
                .count();

        long cancelled = appointmentList.stream()
                .filter(a -> "Cancelled".equals(a.getStatus()))
                .count();

        totalAppointmentsLabel.setText(String.valueOf(total));

        pendingLabel.setText(String.valueOf(pending));

        confirmedLabel.setText(String.valueOf(confirmed));

        cancelledLabel.setText(String.valueOf(cancelled));

    }

    // Refresh appointment list
    @FXML
    private void handleRefresh() {

        loadAppointments();

    }

    // Reschedule selected appointment
    @FXML
    private void handleReschedule() {

        ClientAppointment selected =
                appointmentsTable.getSelectionModel().getSelectedItem();

        if (selected == null) {

            showWarning("Please select an appointment first.");

            return;
        }

        if ("Cancelled".equals(selected.getStatus())) {

            showWarning(
                    "A cancelled appointment cannot be rescheduled."
            );

            return;
        }

        Dialog<LocalDate> dialog = new Dialog<>();

        dialog.setTitle("Reschedule Appointment");

        dialog.setHeaderText(
                "Select your new preferred appointment date."
        );

        ButtonType saveButton =
                new ButtonType("Save Date", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane().getButtonTypes().addAll(
                saveButton,
                ButtonType.CANCEL
        );

        DatePicker datePicker =
                new DatePicker(selected.getAppointmentDate());

        datePicker.setDayCellFactory(picker ->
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

        dialog.getDialogPane().setContent(
                new VBox(10,
                        new Label("New Appointment Date:"),
                        datePicker)
        );

        dialog.setResultConverter(button -> {

            if (button == saveButton) {
                return datePicker.getValue();
            }

            return null;

        });

        Optional<LocalDate> result = dialog.showAndWait();

        if (result.isEmpty()) {
            return;
        }

        LocalDate newDate = result.get();

        if (newDate.isBefore(LocalDate.now())) {

            showWarning("Please select a valid future date.");

            return;
        }

        selected.setAppointmentDate(newDate);

        // A rescheduled request requires confirmation again.
        selected.setStatus("Pending");

        try {

            AppointmentStorage.updateAppointment(selected);

            appointmentsTable.refresh();

            updateSummary();

            statusLabel.setText(
                    "Appointment rescheduled successfully."
            );

        } catch (IOException e) {

            showError("Rescheduling Error", e.getMessage());

            loadAppointments();

        }

    }

    // Cancel selected appointment
    @FXML
    private void handleCancel() {

        ClientAppointment selected =
                appointmentsTable.getSelectionModel().getSelectedItem();

        if (selected == null) {

            showWarning("Please select an appointment first.");

            return;
        }

        if ("Cancelled".equals(selected.getStatus())) {

            showWarning("This appointment is already cancelled.");

            return;
        }

        Alert confirmation =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirmation.setTitle("Cancel Appointment");

        confirmation.setHeaderText(
                "Are you sure you want to cancel this appointment?"
        );

        confirmation.setContentText(
                "Appointment ID: " + selected.getAppointmentId()
        );

        Optional<ButtonType> response =
                confirmation.showAndWait();

        if (response.isPresent() &&
                response.get() == ButtonType.OK) {

            selected.setStatus("Cancelled");

            try {

                AppointmentStorage.updateAppointment(selected);

                appointmentsTable.refresh();

                updateSummary();

                statusLabel.setText(
                        "Appointment cancelled successfully."
                );

            } catch (IOException e) {

                showError("Cancellation Error", e.getMessage());

                loadAppointments();

            }

        }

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

            stage.setTitle("Law Firm Portal - Client Dashboard");

        } catch (IOException e) {

            showError(
                    "Navigation Error",
                    "Unable to return to Client Dashboard."
            );

        }

    }

    // Warning dialog
    private void showWarning(String message) {

        Alert alert = new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Appointment Management");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

    // Error dialog
    private void showError(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

}