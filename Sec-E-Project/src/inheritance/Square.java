package inheritance;

public class Square extends Shape {
    Square(float length) {
        super(length);
    }
    // @Override //I cannot do this since parent's method is declared as final
    // public final void greetMessage(){
    // System.out.println("Welcome to Square Class!!!");
    // }

    @Override
    public void area() {
        this.greetMessage();
        System.out.println("Area of Square =" + (length * length));
    }

    public void area(float length) {
        System.out.println("Area of Square =" + (length * length));
    }

    @Override
    public void perimeter() {
        System.out.println("Perimeter of Square=" + (4 * length));
    }

    public void perimeter(float length) {
        System.out.println("Perimeter of Square=" + (4 * length));
    }
}
