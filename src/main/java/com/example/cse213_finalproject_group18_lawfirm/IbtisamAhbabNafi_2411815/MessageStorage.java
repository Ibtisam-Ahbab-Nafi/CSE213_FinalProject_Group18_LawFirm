package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class MessageStorage {

    private static final Path DATA_FILE =
            Paths.get(
                    System.getProperty("user.home"),
                    ".lawfirm-client",
                    "messages.dat"
            );

    // Load all messages
    public static synchronized List<ClientMessage> loadAll()
            throws IOException {

        if (!Files.exists(DATA_FILE)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             Files.newInputStream(DATA_FILE))) {

            Object data = input.readObject();

            if (!(data instanceof List<?>)) {
                throw new IOException("Invalid message data.");
            }

            List<ClientMessage> messages = new ArrayList<>();

            for (Object item : (List<?>) data) {

                if (!(item instanceof ClientMessage)) {
                    throw new IOException("Invalid message record.");
                }

                messages.add((ClientMessage) item);
            }

            return messages;

        } catch (ClassNotFoundException e) {

            throw new IOException(
                    "Unable to read message records.", e
            );
        }
    }

    // Save all messages
    public static synchronized void saveAll(
            List<ClientMessage> messages)
            throws IOException {

        Files.createDirectories(DATA_FILE.getParent());

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             Files.newOutputStream(DATA_FILE))) {

            output.writeObject(new ArrayList<>(messages));
        }
    }

    // Add a message
    public static synchronized void addMessage(
            ClientMessage message)
            throws IOException {

        List<ClientMessage> messages = loadAll();

        messages.add(message);

        saveAll(messages);
    }

    // Load messages belonging to a particular client
    public static synchronized List<ClientMessage> loadForClient(
            int clientId) throws IOException {

        List<ClientMessage> allMessages = loadAll();

        List<ClientMessage> clientMessages = new ArrayList<>();

        for (ClientMessage message : allMessages) {

            if (message.getClientId() == clientId) {
                clientMessages.add(message);
            }
        }

        clientMessages.sort(
                java.util.Comparator.comparing(
                        ClientMessage::getSentAt
                )
        );

        return clientMessages;
    }
}