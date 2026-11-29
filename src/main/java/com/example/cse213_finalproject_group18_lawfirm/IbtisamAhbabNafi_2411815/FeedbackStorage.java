package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackStorage {

    private static final Path DATA_FILE =
            Paths.get(
                    System.getProperty("user.home"),
                    ".lawfirm-client",
                    "feedback.dat"
            );

    // Load all feedback records
    public static synchronized List<ClientFeedback> loadAll()
            throws IOException {

        if (!Files.exists(DATA_FILE)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             Files.newInputStream(DATA_FILE))) {

            Object data = input.readObject();

            if (!(data instanceof List<?>)) {
                throw new IOException("Invalid feedback data.");
            }

            List<ClientFeedback> feedbackList =
                    new ArrayList<>();

            for (Object item : (List<?>) data) {

                if (!(item instanceof ClientFeedback)) {

                    throw new IOException(
                            "Invalid feedback record."
                    );

                }

                feedbackList.add((ClientFeedback) item);
            }

            return feedbackList;

        } catch (ClassNotFoundException e) {

            throw new IOException(
                    "Unable to read feedback records.", e
            );

        }
    }

    // Save all feedback records
    public static synchronized void saveAll(
            List<ClientFeedback> feedbackList)
            throws IOException {

        Files.createDirectories(DATA_FILE.getParent());

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             Files.newOutputStream(DATA_FILE))) {

            output.writeObject(
                    new ArrayList<>(feedbackList)
            );

        }
    }

    // Add new feedback
    public static synchronized void addFeedback(
            ClientFeedback feedback)
            throws IOException {

        List<ClientFeedback> feedbackList = loadAll();

        feedbackList.add(feedback);

        saveAll(feedbackList);

    }

    // Load feedback for a particular client
    public static synchronized List<ClientFeedback> loadForClient(
            int clientId)
            throws IOException {

        List<ClientFeedback> allFeedback = loadAll();

        List<ClientFeedback> clientFeedback =
                new ArrayList<>();

        for (ClientFeedback feedback : allFeedback) {

            if (feedback.getClientId() == clientId) {

                clientFeedback.add(feedback);

            }
        }

        clientFeedback.sort(
                java.util.Comparator.comparing(
                        ClientFeedback::getSubmittedAt
                ).reversed()
        );

        return clientFeedback;

    }
}