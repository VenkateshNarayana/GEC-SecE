package inheritance;

public class TestHierarchical {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.name = "Tommy";
        d1.eat();
        d1.bark();

        Cat c1 = new Cat();
        c1.name = "Sparky";
        c1.eat();
        c1.meow();
    }
}
