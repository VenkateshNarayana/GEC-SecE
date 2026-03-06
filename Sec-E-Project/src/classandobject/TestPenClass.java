package classes;

public class TestPenClass {
    public static void main(String[] args) {
        Pen.showNoOfPenObjectsCreated();

        Pen penObj1 = new Pen();// default constructor
        penObj1.brand = "Camlin";
        penObj1.color = "Red";
        penObj1.inkType = "Ballpoint";
        penObj1.price = 25.0f;
        penObj1.showPenDetails();
        penObj1.defaultMethod();

        Pen penObj2 = new Pen("Parker", 2000.0f, "Blue", "Ink");
        penObj2.showPenDetails();

        Pen.showNoOfPenObjectsCreated();

    }
}
