package inheritance;

public class Cat extends Animal {
    public Cat() {
        this.name = "Cat";
    }

    public Cat(String name) {
        super(name);
    }

    public void eat() {
        System.out.println("\nThe cat-" + this.name + " is eating");
    }

    public void meow() {
        System.out.println("\n" + this.name + " is meowing");
    }

}
