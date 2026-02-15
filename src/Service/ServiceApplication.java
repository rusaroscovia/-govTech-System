package Service;

import Models.Citizen;
import Exception.ApplicationException;


public class ServiceApplication {

    public static final String PENDING = "PENDING";
    public static final String APPROVED = "APPROVED";
    public static final String REJECTED = "REJECTED";

    private String applicationId;
    private Citizen citizen;
    private GovernmentService service;
    private String status;

    public ServiceApplication(String applicationId,
                              Citizen citizen,
                              GovernmentService service) {

        this.applicationId = applicationId;
        this.citizen = citizen;
        this.service = service;
        this.status = PENDING;
    }

    public String getApplicationId() {
        return applicationId;
    }

    public String getStatus() {
        return status;
    }
    public Citizen getCitizen() {
        return citizen;
    }

    public GovernmentService getService() {
        return service;
    }


    public void approve() throws ApplicationException {

        if (status.equals(APPROVED)) {
            throw new ApplicationException("Application is already approved!");
        }

        if (status.equals(REJECTED)) {
            throw new ApplicationException("Cannot approve a rejected application!");
        }

        this.status = APPROVED;
    }

    public void reject() throws ApplicationException {

        if (status.equals(REJECTED)) {
            throw new ApplicationException("Application is already rejected!");
        }

        if (status.equals(APPROVED)) {
            throw new ApplicationException("Cannot reject an approved application!");
        }

        this.status = REJECTED;
    }

    @Override
    public String toString() {
        return "Application ID: " + applicationId +
                "\nModels.Citizen: " + citizen.getName() +
                "\nService: " + service.getServiceName() +
                "\nStatus: " + status +
                "\n-------------------------";
    }
}
