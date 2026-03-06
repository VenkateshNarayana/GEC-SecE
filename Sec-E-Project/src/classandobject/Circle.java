package classandobject;

public class Circle {
    public float radius;
    public double area;
    public double circumference;

    public void computeArea() {
        area = java.lang.Math.PI * java.lang.Math.pow(radius, 2);
        System.out.println("Area of Circle(r=" + radius + ") is " + area);
    }

    public void computeCircumference() {
        circumference = 2 * java.lang.Math.PI * radius;
        System.out.println("Circumference of Circle(r=" + radius + ") is " + circumference);
    }
}
