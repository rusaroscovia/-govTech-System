import Collections.Manager;
import Models.Citizen;
import Service.GovernmentService;
import Service.NationalityCertificate;
import Service.ServiceApplication;
import Service.VisaApplication;
import Exception.ApplicationException;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException, ApplicationException {

        Scanner sc = new Scanner(System.in);
        Manager manager = new Manager();

        System.out.println("Welcome to GovTech-System Services");
        Thread.sleep(500);


        int choice;

        System.out.println("\n1. Apply for Service");
        System.out.println("2. View All Applications");
        System.out.println("3. Approve Application");
        System.out.println("4. Exit");
        System.out.print("Make your choice: ");

        choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

            case 1: {

                System.out.print("Enter Models.Citizen ID: ");
                String id = sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                Citizen citizen = new Citizen(id, name, email);

                System.out.println("Choose Service:");
                System.out.println("1. Nationality Certificate");
                System.out.println("2. Visa Application");

                int serviceChoice = sc.nextInt();
                sc.nextLine();

                GovernmentService service;

                if (serviceChoice == 1) {
                    service = new NationalityCertificate();
                } else {
                    service = new VisaApplication();
                }

                System.out.print("Enter Application ID: ");
                String appId = sc.nextLine();

                ServiceApplication application =
                        new ServiceApplication(appId, citizen, service);

                manager.addApplication(application);

                System.out.println("Application submitted successfully!");
                break;
            }

            case 2: {
                System.out.println("\nAll Applications:");
                manager.displayAllApplications();
                break;
            }

            case 3: {
                System.out.print("Enter Application ID to approve: ");
                String appId = sc.nextLine();

                manager.approveApplication(appId);
                System.out.println("Application approved successfully!");
                break;
            }

            case 4: {
                System.out.println("Thank you for using GovTech-System Services");
                break;
            }

            default: {
                System.out.println("Invalid choice  Please try again");
            }
        }

        manager.saveToFile();
    }
}
