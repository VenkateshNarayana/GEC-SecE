public class ArrayStatistics {
    public static void main(String[] args) {
        int[] array1 = new int[5];
        int array2[] = new int[] { 5, 1, 8, 4, 3 };
        int array3[] = { 6, 3, 5, 2, 10 };
        int max, min, sum = 0;
        max = min = array2[0];
        System.out.println("Array1 values" + java.util.Arrays.toString(array1));
        System.out.println("Array2 values" + java.util.Arrays.toString(array2));
        for (int i = 0; i < array2.length; i++) {
            sum += array2[i];
            if (max < array2[i]) {
                max = array2[i];
            }
            if (min > array2[i]) {
                min = array2[i];
            }
        }
        System.out.println("MAX value=" + max);
        System.out.println("MIN value=" + min);
        System.out.println("Sum =" + sum);
        System.out.println("Average=" + ((float) sum / array2.length));
        System.out.println("Array3 values" + java.util.Arrays.toString(array3));

    }
}
