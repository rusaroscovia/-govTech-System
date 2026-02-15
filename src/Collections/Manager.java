package Collections;

import Service.ServiceApplication;
import Exception.ApplicationException;

import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Manager {

    private ArrayList<ServiceApplication> applications;

    public Manager() {
        applications = new ArrayList<>();
    }


    public void addApplication(ServiceApplication app) {
        applications.add(app);
        System.out.println("Application added successfully.");
    }


    public ServiceApplication findApplicationById(String id) {
        for (ServiceApplication app : applications) {
            if (app.getApplicationId().equals(id)) {
                return app;
            }
        }
        return null;
    }


    public void approveApplication(String id) throws ApplicationException {

        ServiceApplication app = findApplicationById(id);

        if (app == null) {
            throw new ApplicationException("Application with ID " + id + " not found!");
        }

        app.approve();
        System.out.println("Application approved successfully.");
    }


    public void displayAllApplications() {

        if (applications.isEmpty()) {
            System.out.println("No applications available.");
            return;
        }

        for (ServiceApplication app : applications) {
            System.out.println(app);
        }
    }


    public void saveToFile() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("applications.txt"))) {

            for (ServiceApplication app : applications) {

                writer.write("Application ID: " + app.getApplicationId());
                writer.newLine();

                writer.write("Citizen Name: " + app.getCitizen().getName());
                writer.newLine();

                writer.write("Service: " + app.getService().getServiceName());
                writer.newLine();

                writer.write("Status: " + app.getStatus());
                writer.newLine();

                writer.write("-----------------------------");
                writer.newLine();
            }

            System.out.println("Applications saved to file successfully.");

        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }
}
