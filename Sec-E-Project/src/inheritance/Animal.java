package inheritance;

public class Animal {
    public String name;

    public Animal() {
        this.name = "Animal";
    }

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println("\n" + this.name + " is eating");
    }
}
