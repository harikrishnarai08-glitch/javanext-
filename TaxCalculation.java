abstract class TaxPayer {
    private double income;
    public TaxPayer(double income) throws Exception {
        setIncome(income);
    }
    public double getIncome() {
        return income;
    }
    public final void setIncome(double income) throws Exception {
        if (income < 0) {
            throw new Exception("Invalid income");
        }
        this.income = income;
    }
    public abstract double calculateTax() throws Exception;
}
class Individual extends TaxPayer {
    public Individual(double income) throws Exception {
        super(income);
    }
    @Override
    public double calculateTax() {
        return getIncome() * 0.10;
    }
}
class Business extends TaxPayer {
    public Business(double income) throws Exception {
        super(income);
    }
    @Override
    public double calculateTax() {
        return getIncome() * 0.20;
    }
}
class Freelancer extends TaxPayer {
    public Freelancer(double income) throws Exception {
        super(income);
    }
    @Override
    public double calculateTax() {
        return getIncome() * 0.15;
    }
}
public class TaxCalculation {
    public static void main(String[] args) {
        try {
            TaxPayer[] taxpayers = {
                new Individual(50000),
                new Business(100000),
                new Freelancer(75000)
            };
            for (TaxPayer t : taxpayers) {
                System.out.println(t.getClass().getSimpleName() + " Tax: " + t.calculateTax());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
