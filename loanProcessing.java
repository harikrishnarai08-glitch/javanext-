class InvalidLoanAmountException extends Exception {
    public InvalidLoanAmountException(String message) {
        super(message);
    }
}
abstract class Loan {
    private double amount;
    public Loan(double amount) throws InvalidLoanAmountException {
        setAmount(amount);
    }
    public double getAmount() {
        return amount;
    }
    public final  void setAmount(double amount) throws InvalidLoanAmountException {
        if (amount <= 0) {
            throw new InvalidLoanAmountException("Loan amount must be greater than zero.");
        }
        this.amount = amount;
    }
    public abstract double calculateInterest();
}
class HomeLoan extends Loan {
    public HomeLoan(double amount) throws InvalidLoanAmountException {
        super(amount);
    }
    @Override
    public double calculateInterest() {
        return getAmount() * 0.07;
    }
}
class CarLoan extends Loan {
    public CarLoan(double amount) throws InvalidLoanAmountException {
        super(amount);
    }
    @Override
    public double calculateInterest() {
        return getAmount() * 0.08;
    }
}
class EducationLoan extends Loan {
    public EducationLoan(double amount) throws InvalidLoanAmountException {
        super(amount);
    }
    @Override
    public double calculateInterest() {
        return getAmount() * 0.05;
    }
}
public class loanProcessing {
    public static void main(String[] args) {
        try {
            Loan[] loans = {
                new HomeLoan(100000),
                new CarLoan(50000),
                new EducationLoan(75000)
            };
            for (Loan loan : loans) {
          //reflection method//
             System.out.println(loan.getClass().getSimpleName() + " Interest: " + loan.calculateInterest());
            }
        } catch (InvalidLoanAmountException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}