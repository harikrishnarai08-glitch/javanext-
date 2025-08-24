abstract class Animal {
    private String name;

    public Animal(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Animal name cannot be empty.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void makeSound();
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " barks");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + "  Meows");
    }
}

class Cow extends Animal {
    public Cow(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + "  Moos");
    }
}

public class AnimalSound {
    public static void main(String[] args) {
        try {
            Animal[] animals = {
                new Dog("Tommy"),
                new Cat("Alisha"),
                new Cow("Marie")
            };
            for (Animal a : animals) {
                playSound(a);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static void playSound(Animal animal) {
        animal.makeSound();
    }
}
