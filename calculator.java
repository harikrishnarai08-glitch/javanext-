class Calculator {
    private double lastResult;

    public Calculator() {
        this.lastResult = 0;
    }

    public double getLastResult() {
        return lastResult;
    }

    public int add(int a, int b) {
        lastResult = a + b;
        return (int) lastResult;
    }

    public double add(double a, double b) {
        lastResult = a + b;
        return lastResult;
    }

    public int subtract(int a, int b) {
        lastResult = a - b;
        return (int) lastResult;
    }

    public int multiply(int a, int b) {
        lastResult = a * b;
        return (int) lastResult;
    }

    public double divide(double a, double b) throws Exception {
        if (b == 0) throw new Exception("Division by zero");
        lastResult = a / b;
        return lastResult;
    }
}
public class calculator {
    public static void main(String[] args) {
        try {
            Calculator c = new Calculator();
            System.out.println("Add: " + c.add(5, 3));
            System.out.println("Divide: " + c.divide(10, 2));
            System.out.println("Last Result: " + c.getLastResult());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
