public class FindingMaxOf3Numbers {
    public static void main(String[] args) {
        short x = 95, y = 56, z = 134;
        // solution 1 - using nested if
        if (x > y) {
            if (x > z) {
                System.out.println("Greatest is x=" + x);
            } else {
                System.out.println("Greatest is z=" + z);
            }
        } else {
            if (y > z) {
                System.out.println("Greatest is y=" + y);
            } else {
                System.out.println("Greatest is z=" + z);
            }
        }
        // soultion 2 - use logical and relational
        if (x > y && x > z) {
            System.out.println("Greatest is x=" + x);
        } else if (y > z) {
            System.out.println("Greatest is y=" + y);
        } else {
            System.out.println("Greatest is z=" + z);
        }

        // solution 3 using ternary(?:)
        int maxOf2 = x > y ? (x > z ? x : z) : (y > z ? y : z);
        System.out.println("Max of " + x + " , " + y + " ," + z + " is " + maxOf2);
    }
}
