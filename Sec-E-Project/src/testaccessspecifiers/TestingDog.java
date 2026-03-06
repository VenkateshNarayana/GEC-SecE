package testaccessspecifiers;

import inheritance.Animal;
import inheritance.Dog;

public class TestingDog {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.bark();

        Animal a1 = new Animal();
        a1.name = "Animal";// cannot access as it is now made protected
        a1.eat();// cannot access as it is now made protected
    }
}
