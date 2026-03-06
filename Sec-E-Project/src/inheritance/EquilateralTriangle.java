package inheritance;

public class EquilateralTriangle extends Shape {
    EquilateralTriangle(float side) {
        this.length = side;
    }

    @Override
    public void area() {
        double area = java.lang.Math.sqrt(3) / 4.0f * (this.length * this.length);
        System.out.println("Area of Equilaterale Triangle=" + area);
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter of Triangle=" + (3 * this.length));
    }

}
