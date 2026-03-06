package inheritance;

import classandobject.Circle;

public class TestingDefaultAccessForCircle {
    public static void main(String[] args) {
        Circle cirObj1 = new Circle();
        cirObj1.radius = 7.0f;
        cirObj1.area = 245.7f;
        cirObj1.computeArea();
        cirObj1.computeCircumference();
    }
}
