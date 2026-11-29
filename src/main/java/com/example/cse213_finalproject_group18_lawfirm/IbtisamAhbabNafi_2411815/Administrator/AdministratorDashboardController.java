package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815.Administrator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

public class AdministratorDashboardController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private Label pageTitleLabel;

    @FXML
    private Label pageDescriptionLabel;

    @FXML
    private Label administratorNameLabel;

    @FXML
    private Label administratorEmailLabel;

    @FXML
    private Label contentLabel;

    @FXML
    private Button dashboardButton;

    private Administrator administrator;

    @FXML
    public void initialize() {
        showDashboard();
    }

    public void setAdministrator(Administrator administrator) {
        this.administrator = administrator;

        if (administrator != null) {
            welcomeLabel.setText(
                    "Welcome, " + administrator.getFullName() + "!"
            );

            administratorNameLabel.setText(
                    administrator.getFullName()
            );

            administratorEmailLabel.setText(
                    administrator.getEmail()
            );
        }
    }

    @FXML
    private void showDashboard() {
        pageTitleLabel.setText("Administrative Dashboard");
        pageDescriptionLabel.setText(
                "Overview of your law firm's operations."
        );

        contentLabel.setText(
                "Welcome to the Law Firm Administration Portal.\n\n" +
                        "Select a module from the sidebar to manage your law firm."
        );
    }

    @FXML
    private void showUserManagement() {
        showModule(
                "User Management",
                "Create, update, deactivate, search, and manage user accounts."
        );
    }

    @FXML
    private void showLawyerManagement() {
        showModule(
                "Lawyer Management",
                "Manage lawyer profiles, qualifications, specializations, and availability."
        );
    }

    @FXML
    private void showServicesManagement() {
        showModule(
                "Services & Practice Areas",
                "Create, update, organize, activate, and deactivate legal services."
        );
    }

    @FXML
    private void showAppointmentManagement() {
        showModule(
                "Appointment Management",
                "Manage lawyer schedules, appointment slots, and bookings."
        );
    }

    @FXML
    private void showCaseManagement() {
        showModule(
                "Case Management",
                "Create, assign, update, archive, and monitor legal cases."
        );
    }

    @FXML
    private void showRolesPermissions() {
        showModule(
                "Roles & Permissions",
                "Manage staff roles and system access permissions."
        );
    }

    @FXML
    private void showReports() {
        showModule(
                "Administrative Reports",
                "Generate reports about clients, cases, appointments, staff, and operations."
        );
    }

    private void showModule(String title, String description) {
        pageTitleLabel.setText(title);
        pageDescriptionLabel.setText(description);

        contentLabel.setText(
                title + "\n\n" +
                        "This module is ready for implementation.\n\n" +
                        description
        );
    }

    @FXML
    private void signOut() {
        contentLabel.setText(
                "Sign Out will be connected to the Login screen in the next stage."
        );
    }
}