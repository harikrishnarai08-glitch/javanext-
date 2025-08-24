abstract class Person {
    private String name;
    public Person(String name) throws Exception {
        if (name == null || name.isEmpty()) throw new Exception("Invalid name");
        this.name = name;
    }
    public String getName() { return name; }
}
class Doctor extends Person {
    public Doctor(String name) throws Exception { super(name); }
}
class Patient extends Person {
    public Patient(String name) throws Exception { super(name); }
}
public class hospital {
    public static void main(String[] args) {
        try {
            Doctor d = new Doctor("Dr. Smith");
            Patient p = new Patient("John Doe");
            System.out.println("Doctor: " + d.getName());
            System.out.println("Patient: " + p.getName());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}