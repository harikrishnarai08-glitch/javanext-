
abstract class Appliance {
    private final String name;
    private boolean isOn;
    public Appliance(String name) {
        this.name = name;
        this.isOn = false;
    }
    public String getName() {
        return name;
    }

    public boolean isOn() {
        return isOn;
    }
    public void turnOn() {
        if (isOn) {
            throw new IllegalStateException(name + " is already ON.");
        }
        isOn = true;
        System.out.println(name + " On");
    }
    public void turnOff() {
        if (!isOn) {
            throw new IllegalStateException(name + " is already OFF.");
        }
        isOn = false;
        System.out.println(name + " Off");
    }
}
class Fan extends Appliance {
    public Fan() {
        super("Fan");
    }
}
class Light extends Appliance {
    public Light() {
        super("Light");
    }
}
class AC extends Appliance {
    public AC() {
        super("AC");
    }
}
public class ApplianceControl {
    public static void main(String[] args) {
        Appliance[] appliances = { new Fan(), new Light(), new AC() };
        for (Appliance a : appliances) {
            try {
                a.turnOn();     
                a.turnOn();    
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
            try {
                a.turnOff();    
                a.turnOff();   
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println(); 
        }
    }
}