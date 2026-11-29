package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceStorage {

    private static final Path DATA_FILE =
            Paths.get(
                    System.getProperty("user.home"),
                    ".lawfirm-client",
                    "invoices.dat"
            );

    // Load all invoices
    public static synchronized List<ClientInvoice> loadAll()
            throws IOException {

        if (!Files.exists(DATA_FILE)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             Files.newInputStream(DATA_FILE))) {

            Object data = input.readObject();

            if (!(data instanceof List<?>)) {
                throw new IOException("Invalid invoice data.");
            }

            List<ClientInvoice> invoices = new ArrayList<>();

            for (Object item : (List<?>) data) {

                if (!(item instanceof ClientInvoice)) {
                    throw new IOException("Invalid invoice record.");
                }

                invoices.add((ClientInvoice) item);
            }

            return invoices;

        } catch (ClassNotFoundException e) {

            throw new IOException(
                    "Unable to read invoice records.", e
            );
        }
    }

    // Save all invoices
    public static synchronized void saveAll(
            List<ClientInvoice> invoices)
            throws IOException {

        Files.createDirectories(DATA_FILE.getParent());

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             Files.newOutputStream(DATA_FILE))) {

            output.writeObject(new ArrayList<>(invoices));
        }
    }

    // Add a new invoice
    public static synchronized void addInvoice(
            ClientInvoice invoice)
            throws IOException {

        List<ClientInvoice> invoices = loadAll();

        invoices.add(invoice);

        saveAll(invoices);
    }

    // Update an existing invoice
    public static synchronized void updateInvoice(
            ClientInvoice updatedInvoice)
            throws IOException {

        List<ClientInvoice> invoices = loadAll();

        boolean found = false;

        for (int i = 0; i < invoices.size(); i++) {

            if (invoices.get(i).getInvoiceId()
                    .equals(updatedInvoice.getInvoiceId())) {

                invoices.set(i, updatedInvoice);

                found = true;

                break;
            }
        }

        if (!found) {
            throw new IOException("Invoice not found.");
        }

        saveAll(invoices);
    }

    // Load invoices belonging to a particular client
    public static synchronized List<ClientInvoice> loadForClient(
            int clientId) throws IOException {

        List<ClientInvoice> allInvoices = loadAll();

        List<ClientInvoice> clientInvoices = new ArrayList<>();

        for (ClientInvoice invoice : allInvoices) {

            if (invoice.getClientId() == clientId) {

                clientInvoices.add(invoice);

            }
        }

        return clientInvoices;
    }
}