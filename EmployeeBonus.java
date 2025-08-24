class Employee {
    private String name;
    private double salary;
    public Employee(String name, double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.name = name;
        this.salary = salary;
    }
    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }
    public double calculateBonus() {
        return 0;
    }
}
class PermanentEmployee extends Employee {
    public PermanentEmployee(String name, double salary) {
        super(name, salary);
    }
    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }
}
class ContractEmployee extends Employee {
    public ContractEmployee(String name, double salary) {
        super(name, salary);
    }
    @Override
    public double calculateBonus() {
        return getSalary() * 0.05; 
    }
}
public class EmployeeBonus {
    public static void main(String[] args) {
        try {
            Employee emp1 = new PermanentEmployee("Shreyash", 60000);
            Employee emp2 = new ContractEmployee("Alisha", 40000);
            System.out.println(emp1.getName() + "'s Bonus: " + emp1.calculateBonus());
            System.out.println(emp2.getName() + "'s Bonus: " + emp2.calculateBonus());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}