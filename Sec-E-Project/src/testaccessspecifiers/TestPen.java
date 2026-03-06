package testaccessspecifiers;

import classes.Pen;

public class TestPen {
    public static void main(String[] args) {
        Pen penObj1 = new Pen("Parker", 100.0f, "Black", "Ballpoint");
        penObj1.showPenDetails();
        // penObj1.defaultMethod();//this is not visible as it is default method
    }
}
