package classes;

public class Pen {
    public String brand;
    public float price;
    public String color;
    public String inkType;
    private static int penCount;

    public Pen() {
        this.brand = "Not Specified";
        this.price = 0.0f;
        this.color = "Not Specified";
        this.inkType = "Not Specified";
        penCount++; // increment the pen object count
    }

    public Pen(String brand, float price, String color, String inkType) {
        this.brand = brand;
        this.price = price;
        this.color = color;
        this.inkType = inkType;
        penCount++; // increment the pen object count
    }

    void defaultMethod() {
        System.out.println("This will not be accessible outside the package!!!");
    }

    public void showPenDetails() {
        String brand;
        brand = "MyBrand";
        int penCount = 100;
        System.out.println("Pen (" + this.brand + ")  Color:" + this.color);
        System.out.println("Price:" + this.price);
        System.out.println("Type:" + this.inkType);
        System.out.println("PenCount:" + Pen.penCount);
    }

    public static void showNoOfPenObjectsCreated() {
        System.out.println("No of Pens created so far:" + penCount);
    }
}
