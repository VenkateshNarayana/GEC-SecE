package inheritance;

public class TestingDynamicDispatch {
    public static void main(String[] args) {
        // Animal aniObj = new Animal();
        // aniObj.eat();
        // // Animal aniObj2 = new Animal("Hitherto");
        // // aniObj2.eat();
        // Dog dogObj = new Dog("Tummy");
        // dogObj.eat();
        // Cat catObj = new Cat("Flexy");
        // catObj.eat();

        Animal aniObj1[] = { new Animal(), new Dog(), new Cat() };
        for (Animal obj : aniObj1) {
            obj.eat();
        }
        for (int i = 0; i < aniObj1.length; i++) {
            aniObj1[i].eat();
        }
    }
}
