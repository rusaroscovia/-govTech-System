public class VisaApplication extends GovernmentService {

    public VisaApplication() {
        super("VisaApplication", 10.0);
    }

    @Override
    public String getServiceType() {
        return "VisaApplication";
    }
}
