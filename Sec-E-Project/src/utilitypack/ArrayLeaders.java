import java.util.Arrays;

public class ArrayLeaders {
    public static void main(String[] args) {
        int array1[] = { 3, 4, 8, 1, 5 };
        System.out.println("Array:" + Arrays.toString(array1));
        System.out.println("Leader :" + array1[array1.length - 1]);
        for (int i = (array1.length - 1) - 1; i >= 0; i--) {
            if (array1[i] > array1[i + 1]) {
                System.out.println("Leader:" + array1[i]);
            }
        }
    }
}
