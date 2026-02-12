public class Main {
    public static void main(String[] args) {

        Manager manager = new Manager();

        Citizen citizen1 = new Citizen("25817", "Keza", "keza12@gmail.com");
        Citizen citizen2 = new Citizen("25820", "Nziza", "nziza90@gmail.com");

        GovernmentService service1 = new NationalityCertificate();
        GovernmentService service2 = new VisaApplication();

        ServiceApplication application1 =
                new ServiceApplication("001", citizen1, service1);

        ServiceApplication application2 =
                new ServiceApplication("002", citizen2, service2);

        manager.addApplication(application1);
        manager.addApplication(application2);

        System.out.println("\nAll Applications:");
        manager.displayAllApplications();

        try {
            System.out.println("\nApproving application 002...");
            manager.approveApplication("002");

        } catch (ApplicationException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nAfter approval:");
        manager.displayAllApplications();


        manager.saveToFile();
    }
}
