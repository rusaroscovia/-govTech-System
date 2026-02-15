package Service;

public class NationalityCertificate extends GovernmentService {

    public NationalityCertificate() {
        super("Service.NationalityCertificate", 5.0);
    }

    @Override
    public String getServiceType() {
        return "Service.NationalityCertificate";
    }
}
