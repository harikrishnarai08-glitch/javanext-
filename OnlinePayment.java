abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }
    public abstract void processPayment() throws Exception;
}
class CreditCard extends Payment {
    private final String cardNumber;

    public CreditCard(String cardNumber, double amount) {
        super(amount);
        this.cardNumber = cardNumber;
    }
    @Override
    public void processPayment() throws Exception {
        if (amount <= 0) {
            throw new Exception("Invalid amount.");
        }
        if (cardNumber == null || cardNumber.length() != 16) {
            throw new Exception("Invalid card number.");
        }
        System.out.println("Paid " + amount + " via Credit Card with " + cardNumber.substring(12));
    }
}
class UPI extends Payment {
    private final String upiId;

    public UPI(String upiId, double amount) {
        super(amount);
        this.upiId = upiId;
    }
    @Override
    public void processPayment() throws Exception {
        if (amount <= 0) {
            throw new Exception("Invalid amount.");
        }
        if (upiId == null || !upiId.contains("@")) {
            throw new Exception("Invalid UPI ID.");
        }
        System.out.println("Paid " + amount + " via UPI ID " + upiId);
    }
}
class NetBanking extends Payment {
    private final String accountNumber;

    public NetBanking(String accountNumber, double amount) {
        super(amount);
        this.accountNumber = accountNumber;
    }
    @Override
    public void processPayment() throws Exception {
        if (amount <= 0) {
            throw new Exception("Invalid amount for Net Banking payment.");
        }
        if (accountNumber == null || accountNumber.length() < 10) {
            throw new Exception("Invalid account number.");
        }
        System.out.println("Paid " + amount + " via Net Banking from account " + accountNumber);
    }
}
public class OnlinePayment {
    public static void main(String[] args) {
        Payment[] payments = {
            new CreditCard("1234567890123456", 500),
            new UPI("manav@upi", 300),
            new NetBanking("9876543210", 0)
        };
        for (Payment p : payments) {
            try {
                p.processPayment();
            } catch (Exception e) {
                System.out.println("Payment failed: " + e.getMessage());
            }
        }
    }
}