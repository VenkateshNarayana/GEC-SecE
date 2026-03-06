package inheritance;

public class Dog extends Animal {
    public void bark() {
        System.out.println("\n" + this.name + " is barking");
    }

    public Dog() {
        this.name = "Dog";
    }

    public Dog(String name) {
        // this.name = name; // this is not reusin the code
        super(name);
    }

    public void eat() {
        super.eat();
        System.out.println("\nThe dog-" + this.name + " is eating");
    }
}
