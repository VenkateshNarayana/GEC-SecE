package inheritance;

public class Rectangle extends Shape {
    Rectangle(float length, float breadth) {
        super(length, breadth);
    }

    @Override
    public void area() {
        float area = this.length * this.breadth;
        System.out.println("\nArea of Rectangle=" + area);
    }

    @Override
    public void perimeter() {
        float perimeter = 2 * (this.length + this.breadth);
        System.out.println("Perimeter of Rectangle=" + perimeter);
    }

    @Override
    public void circumference() {
        super.circumference();
        System.out.println("Cannot compute Circumference for a RECTANGLE");
    }
}
