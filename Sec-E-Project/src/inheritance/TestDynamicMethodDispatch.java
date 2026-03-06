package inheritance;

public class TestDynamicMethodDispatch {
    public static void main(String[] args) {
        Shape shpObj1 = new Rectangle(10.0f, 20.0f);
        shpObj1.area();

        Shape shpObjArray[] = { new Rectangle(10.0f, 20.0f),
                new EquilateralTriangle(9.0f),
                new Square(5.0f),
                new Circle(6.0f) };
        for (int i = 0; i < shpObjArray.length; i++) {
            shpObjArray[i].area();
        }
    }
}
