package inheritance;

public class Circle extends Shape {

    // parameterised constructor
    public Circle(float radius) {
        super(radius);
    }

    @Override
    public void area() {
        double area = java.lang.Math.PI * java.lang.Math.pow(this.radius, 2);
        System.out.println("Area of Circle:" + area);
    }

    @Override
    public void circumference() {
        double circumference = 2 * java.lang.Math.PI * radius;
        System.out.println("Circumference of Circle:" + circumference);
    }

}
