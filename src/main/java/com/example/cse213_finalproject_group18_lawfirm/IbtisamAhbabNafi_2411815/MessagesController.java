package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class MessagesController {

    private Client client;

    @FXML
    private ListView<ClientMessage> messagesList;

    @FXML
    private TextArea messageInput;

    @FXML
    private Button sendButton;

    @FXML
    private Button backButton;

    @FXML
    private Label conversationLabel;

    @FXML
    private Label statusLabel;

    private final ObservableList<ClientMessage> messageList =
            FXCollections.observableArrayList();

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

    @FXML
    public void initialize() {

        messagesList.setItems(messageList);

        configureMessageCells();

    }

    // Receive logged-in client
    public void setClient(Client client) {

        this.client = client;

        if (client == null) {

            conversationLabel.setText(
                    "No client account selected"
            );

            messageInput.setDisable(true);

            sendButton.setDisable(true);

            statusLabel.setText(
                    "Please log in through a Client account."
            );

            return;
        }

        conversationLabel.setText(
                "Conversation with your assigned lawyer"
        );

        messageInput.setDisable(false);

        sendButton.setDisable(false);

        loadMessages();

    }

    // Configure chat bubbles
    private void configureMessageCells() {

        messagesList.setCellFactory(list -> new ListCell<>() {

            @Override
            protected void updateItem(
                    ClientMessage message,
                    boolean empty) {

                super.updateItem(message, empty);

                if (empty || message == null) {

                    setGraphic(null);

                    setText(null);

                    setStyle("-fx-background-color: transparent;");

                    return;
                }

                Label senderLabel =
                        new Label(message.getSender());

                senderLabel.setStyle(
                        "-fx-font-size: 10px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-text-fill: #667085;"
                );

                Label contentLabel =
                        new Label(message.getContent());

                contentLabel.setWrapText(true);

                contentLabel.setMaxWidth(450);

                contentLabel.setStyle(
                        "-fx-font-size: 12px;" +
                                "-fx-text-fill: #102A4C;"
                );

                Label timeLabel =
                        new Label(
                                message.getSentAt()
                                        .format(TIME_FORMAT)
                        );

                timeLabel.setStyle(
                        "-fx-font-size: 9px;" +
                                "-fx-text-fill: #667085;"
                );

                VBox bubble = new VBox(
                        6,
                        senderLabel,
                        contentLabel,
                        timeLabel
                );

                bubble.setPadding(new Insets(10));

                bubble.setMaxWidth(500);

                HBox row = new HBox(bubble);

                row.setPadding(new Insets(5, 10, 5, 10));

                if (message.isFromClient()) {

                    row.setAlignment(Pos.CENTER_RIGHT);

                    bubble.setStyle(
                            "-fx-background-color: #DCEBFF;" +
                                    "-fx-background-radius: 10px;"
                    );

                } else {

                    row.setAlignment(Pos.CENTER_LEFT);

                    bubble.setStyle(
                            "-fx-background-color: #F0F2F5;" +
                                    "-fx-background-radius: 10px;"
                    );

                }

                setGraphic(row);

                setText(null);

                setStyle("-fx-background-color: transparent;");

            }

        });

    }

    // Load messages
    private void loadMessages() {

        if (client == null) {
            return;
        }

        try {

            messageList.setAll(
                    MessageStorage.loadForClient(
                            client.getClientId()
                    )
            );

            if (messageList.isEmpty()) {

                statusLabel.setText(
                        "No messages yet. Start your conversation below."
                );

            } else {

                statusLabel.setText(
                        "Conversation loaded successfully."
                );

                messagesList.scrollTo(
                        messageList.size() - 1
                );

            }

        } catch (IOException e) {

            showError(
                    "Loading Error",
                    e.getMessage()
            );

        }

    }

    // Send message
    @FXML
    private void handleSendMessage() {

        if (client == null) {

            showWarning(
                    "Please log in to send a message."
            );

            return;
        }

        String content = messageInput.getText().trim();

        if (content.isEmpty()) {

            showWarning(
                    "Please enter a message first."
            );

            return;
        }

        String messageID = "MSG-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        ClientMessage message =
                new ClientMessage(

                        messageID,

                        client.getClientId(),

                        client.getFullName(),

                        content,

                        LocalDateTime.now(),

                        true
                );

        try {

            MessageStorage.addMessage(message);

            messageList.add(message);

            messagesList.scrollTo(
                    messageList.size() - 1
            );

            messageInput.clear();

            statusLabel.setText(
                    "Message sent successfully."
            );

        } catch (IOException e) {

            showError(
                    "Sending Error",
                    e.getMessage()
            );

        }

    }

    // Refresh conversation
    @FXML
    private void handleRefresh() {

        loadMessages();

    }

    // Return to Client Dashboard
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

    private void showWarning(String message) {

        Alert alert =
                new Alert(Alert.AlertType.WARNING);

        alert.setTitle("Messages");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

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