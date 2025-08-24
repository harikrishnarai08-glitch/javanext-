abstract class Character {
    private final String name;
    private final int health;
    public Character(String name, int health) throws Exception {
        if (name == null || name.isEmpty()) throw new Exception("Invalid name");
        if (health <= 0) throw new Exception("Invalid health");
        this.name = name;
        this.health = health;
    }
    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }
    public abstract void attack(String weapon) throws Exception;
}
class Warrior extends Character {
    public Warrior(String name, int health) throws Exception {
        super(name, health);
    }
    @Override
    public void attack(String weapon) throws Exception {
        if (weapon == null || weapon.isEmpty()) throw new Exception("Warrior needs a weapon");
        System.out.println(getName() + " swings a " + weapon);
    }
}
class Mage extends Character {
    public Mage(String name, int health) throws Exception {
        super(name, health);
    }
    @Override
    public void attack(String weapon) throws Exception {
        if (weapon == null || weapon.isEmpty()) throw new Exception("Mage needs a spell and staff");
        System.out.println(getName() + " casts a spell using " + weapon);
    }
}
class Archer extends Character {
    public Archer(String name, int health) throws Exception {
        super(name, health);
    }
    @Override
    public void attack(String weapon) throws Exception {
        if (weapon == null || weapon.isEmpty()) throw new Exception("Archer needs a bow and arrow");
        System.out.println(getName() + " fires an arrow with " + weapon);
    }
}
public class Game {
    public static void main(String[] args) {
        try {
            Character c1 = new Warrior("Pawan", 100);
            Character c2 = new Mage("Manav", 80);
            Character c3 = new Archer("Karan", 90);
            c1.attack("Sword");
            c2.attack("Staff");
            c3.attack("Bow");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}