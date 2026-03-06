package inheritance;

public abstract class Shape {
    protected float length;
    protected float breadth;
    protected float radius;

    Shape() {
        this.length = this.breadth = this.radius = 0.0f;
    }

    Shape(float length) {
        this.length = this.radius = length;
    }

    Shape(float length, float breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public final void greetMessage() {
        System.out.printf("\nWelcome to Shape Class!!!!");
    }

    public abstract void area();
    // {
    // System.out.println("what does it mean?");
    // }

    public void perimeter() {
        System.out.println("You tell me how to calculate.");
    }

    public void circumference() {
        System.out.println("Circumference is not valid for this shape");
    }
}
