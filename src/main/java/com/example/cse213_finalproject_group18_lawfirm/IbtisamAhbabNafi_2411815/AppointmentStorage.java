package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentStorage {

    private static final Path DATA_FILE =
            Paths.get(
                    System.getProperty("user.home"),
                    ".lawfirm-client",
                    "appointments.dat"
            );

    // Load all appointments
    public static synchronized List<ClientAppointment> loadAll()
            throws IOException {

        if (!Files.exists(DATA_FILE)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             Files.newInputStream(DATA_FILE))) {

            Object data = input.readObject();

            if (!(data instanceof List<?>)) {
                throw new IOException("Invalid appointment data.");
            }

            List<ClientAppointment> appointments =
                    new ArrayList<>();

            for (Object item : (List<?>) data) {

                if (!(item instanceof ClientAppointment)) {
                    throw new IOException("Invalid appointment record.");
                }

                appointments.add((ClientAppointment) item);
            }

            return appointments;

        } catch (ClassNotFoundException e) {

            throw new IOException(
                    "Unable to read appointment records.", e
            );
        }
    }

    // Save all appointments
    public static synchronized void saveAll(
            List<ClientAppointment> appointments)
            throws IOException {

        Files.createDirectories(DATA_FILE.getParent());

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             Files.newOutputStream(DATA_FILE))) {

            output.writeObject(new ArrayList<>(appointments));
        }
    }

    // Add a new appointment
    public static synchronized void addAppointment(
            ClientAppointment appointment)
            throws IOException {

        List<ClientAppointment> appointments = loadAll();

        appointments.add(appointment);

        saveAll(appointments);
    }

    // Update an existing appointment
    public static synchronized void updateAppointment(
            ClientAppointment updatedAppointment)
            throws IOException {

        List<ClientAppointment> appointments = loadAll();

        boolean found = false;

        for (int i = 0; i < appointments.size(); i++) {

            if (appointments.get(i)
                    .getAppointmentId()
                    .equals(updatedAppointment.getAppointmentId())) {

                appointments.set(i, updatedAppointment);
                found = true;
                break;
            }
        }

        if (!found) {
            throw new IOException("Appointment not found.");
        }

        saveAll(appointments);
    }
}