package Service;

public class VisaApplication extends GovernmentService {

    public VisaApplication() {
        super("Service.VisaApplication", 10.0);
    }

    @Override
    public String getServiceType() {
        return "Service.VisaApplication";
    }
}
