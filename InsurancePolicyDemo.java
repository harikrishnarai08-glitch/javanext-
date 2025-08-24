abstract class InsurancePolicy {
    private final String policyHolder;
    private final double rate;
    public InsurancePolicy(String policyHolder, double rate) {
        this.policyHolder = policyHolder;
        this.rate = rate;
    }
    public String getPolicyHolder() {
        return policyHolder;
    }
    public double getRate() {
        return rate;
    }
    public abstract double calculatePremium(int age, double coverage) throws Exception;
}
class HealthInsurance extends InsurancePolicy {
    public HealthInsurance(String policyHolder) {
        super(policyHolder, 0.02); // 2% rate
    }
    @Override
    public double calculatePremium(int age, double coverage) throws Exception {
        if (age < 0 || coverage <= 0) {
            throw new Exception("Invalid data for HealthInsurance");
        }
        return coverage * getRate();
    }
}
class LifeInsurance extends InsurancePolicy {
    public LifeInsurance(String policyHolder) {
        super(policyHolder, 0.03); // 3% rate
    }
    @Override
    public double calculatePremium(int age, double coverage) throws Exception {
        if (age < 0 || coverage <= 0) {
            throw new Exception("Invalid data for LifeInsurance");
        }
        return coverage * getRate();
    }
}
class TravelInsurance extends InsurancePolicy {
    public TravelInsurance(String policyHolder) {
        super(policyHolder, 0.01); // 1% rate
    }
    @Override
    public double calculatePremium(int age, double coverage) throws Exception {
        if (age < 0 || coverage <= 0) {
            throw new Exception("Invalid data for TravelInsurance");
        }
        return coverage * getRate();
    }
}
public class InsurancePolicyDemo {
    public static void main(String[] args) {
        InsurancePolicy[] policies = {
            new HealthInsurance("Manav"),
            new LifeInsurance("Manav"),
            new TravelInsurance("Manav")
        };
        int age = 25;
        double coverage = 100000;
        for (InsurancePolicy policy : policies) {
            try {
                double premium = policy.calculatePremium(age, coverage);
                System.out.println("Policy Type: " + policy.getClass().getSimpleName());
                System.out.println("Policy Holder: " + policy.getPolicyHolder());
                System.out.println("Premium: " + premium);
            } catch (Exception e) {
                System.out.println("Error calculating premium for " + policy.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}