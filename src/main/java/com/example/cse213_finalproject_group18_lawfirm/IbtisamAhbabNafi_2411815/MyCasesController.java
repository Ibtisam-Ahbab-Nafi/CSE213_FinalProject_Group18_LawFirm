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
import java.util.Arrays;

public class MyCasesController {

    // Client Information
    private Client client;

    // Summary Labels
    @FXML
    private Label totalCasesLabel;

    @FXML
    private Label ongoingCasesLabel;

    @FXML
    private Label completedCasesLabel;

    // TableView
    @FXML
    private TableView<LegalCase> casesTable;

    @FXML
    private TableColumn<LegalCase, String> caseIdColumn;

    @FXML
    private TableColumn<LegalCase, String> caseTypeColumn;

    @FXML
    private TableColumn<LegalCase, String> caseTitleColumn;

    @FXML
    private TableColumn<LegalCase, String> caseStatusColumn;

    @FXML
    private TableColumn<LegalCase, String> lawyerColumn;

    // Case Details
    @FXML
    private Label selectedCaseLabel;

    @FXML
    private Label caseStatusDetailLabel;

    @FXML
    private ListView<String> timelineList;

    @FXML
    private ListView<String> hearingsList;

    @FXML
    private ListView<String> updatesList;

    // Navigation Button
    @FXML
    private Button backButton;

    @FXML
    private Button documentsButton;

    // Case Data
    private final ObservableList<LegalCase> caseList =
            FXCollections.observableArrayList();


    // Initialize Page
    @FXML
    public void initialize() {

        configureTable();

        loadSampleCases();

        updateSummary();

        casesTable.setItems(caseList);

        // Listen for case selection
        casesTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldCase, selectedCase) -> {

                    if (selectedCase != null) {
                        displayCaseDetails(selectedCase);
                    }

                });

    }


    // Configure Table Columns
    private void configureTable() {

        caseIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("caseId"));

        caseTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("practiceArea"));

        caseTitleColumn.setCellValueFactory(
                new PropertyValueFactory<>("caseTitle"));

        caseStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        lawyerColumn.setCellValueFactory(
                new PropertyValueFactory<>("assignedLawyer"));

    }


    // Load Temporary Sample Cases
    private void loadSampleCases() {

        caseList.clear();

        caseList.addAll(

                new LegalCase(
                        "CASE-2026-001",
                        "101",
                        "Family Law",
                        "Divorce Proceedings",
                        "Ongoing",
                        "Lawyer A",

                        Arrays.asList(
                                "01 Dec 2026 - Case registered",
                                "03 Dec 2026 - Initial consultation completed",
                                "05 Dec 2026 - Documents submitted"
                        ),

                        Arrays.asList(
                                "15 Dec 2026 - Preliminary hearing",
                                "22 Dec 2026 - Document submission deadline"
                        ),

                        Arrays.asList(
                                "Case successfully registered.",
                                "Initial documents reviewed by assigned lawyer."
                        )
                ),

                new LegalCase(
                        "CASE-2026-002",
                        "101",
                        "Corporate Law",
                        "Contract Dispute",
                        "Pending",
                        "Lawyer B",

                        Arrays.asList(
                                "02 Dec 2026 - Case registered",
                                "04 Dec 2026 - Contract documents received"
                        ),

                        Arrays.asList(
                                "20 Dec 2026 - Initial review deadline"
                        ),

                        Arrays.asList(
                                "Case is awaiting further document review."
                        )
                ),

                new LegalCase(
                        "CASE-2026-003",
                        "101",
                        "Criminal Law",
                        "Property Theft Case",
                        "Completed",
                        "Lawyer C",

                        Arrays.asList(
                                "10 Nov 2026 - Case registered",
                                "15 Nov 2026 - Investigation completed",
                                "25 Nov 2026 - Case closed"
                        ),

                        Arrays.asList(
                                "25 Nov 2026 - Final hearing completed"
                        ),

                        Arrays.asList(
                                "The case has been successfully completed."
                        )
                )

        );

    }


    // Update Summary Cards
    private void updateSummary() {

        int total = caseList.size();

        int completed = 0;

        for (LegalCase legalCase : caseList) {

            if (legalCase.getStatus().equalsIgnoreCase("Completed")
                    || legalCase.getStatus().equalsIgnoreCase("Closed")) {

                completed++;

            }

        }

        int ongoing = total - completed;

        totalCasesLabel.setText(String.valueOf(total));

        ongoingCasesLabel.setText(String.valueOf(ongoing));

        completedCasesLabel.setText(String.valueOf(completed));

    }


    // Display Selected Case Details
    private void displayCaseDetails(LegalCase legalCase) {

        selectedCaseLabel.setText(
                legalCase.getCaseId() + " - " +
                        legalCase.getCaseTitle()
        );

        caseStatusDetailLabel.setText(
                "Current Status: " + legalCase.getStatus() +
                        " | Assigned Lawyer: " + legalCase.getAssignedLawyer()
        );

        timelineList.setItems(
                FXCollections.observableArrayList(
                        legalCase.getTimeline()
                )
        );

        hearingsList.setItems(
                FXCollections.observableArrayList(
                        legalCase.getHearings()
                )
        );

        updatesList.setItems(
                FXCollections.observableArrayList(
                        legalCase.getUpdates()
                )
        );

    }


    // Receive Client Information
    public void setClient(Client client) {

        this.client = client;

        // Later, load cases belonging to this Client from the database.

    }


    // Back to Dashboard
    @FXML
    private void handleBack() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/Client-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            ClientDashboardController controller = loader.getController();

            controller.setClient(client);

            Stage stage = (Stage) backButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle("Law Firm Portal - Client Dashboard");

        } catch (IOException e) {

            e.printStackTrace();

        }

    }

    @FXML
    private void handleOpenDocuments() {

        // Get the selected legal case
        LegalCase selectedCase =
                casesTable.getSelectionModel().getSelectedItem();

        // Check whether a case is selected
        if (selectedCase == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);

            alert.setTitle("No Case Selected");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Please select a legal case before opening its documents."
            );

            alert.showAndWait();

            return;
        }

        try {

            // Load CaseDocuments FXML
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/CaseDocuments-view.fxml")
            );

            Scene scene = new Scene(loader.load());

            // Get the correct controller
            CaseDocumentsController controller =
                    loader.getController();

            // Pass selected case information
            controller.setCaseDetails(
                    selectedCase.getCaseId(),
                    selectedCase.getCaseTitle()
            );

            // Open the document page
            Stage stage = (Stage) documentsButton.getScene().getWindow();

            stage.setScene(scene);

            stage.setTitle("Law Firm Portal - Case Documents");

        } catch (IOException e) {

            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setContentText(
                    "Unable to open the Case Documents page."
            );

            alert.showAndWait();

        }

    }

}