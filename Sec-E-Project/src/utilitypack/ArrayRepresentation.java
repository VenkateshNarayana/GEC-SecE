public class ArrayRepresentation {
    public static void main(String[] args) {
        int[] arr1;
        int arr2[] = { 0 };
        int arr3[] = { 1, 23, 23, 46, 34, 432, 45, 12, 32, 21 };
        arr1 = new int[5];
        arr1[0] = 1;
        arr1[1] = 1;
        arr1[2] = 1;
        arr1[3] = 1;
        arr1[4] = 1;
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println("");
        System.out.println(java.util.Arrays.toString(arr3));
        System.out.println(java.util.Arrays.toString(arr2));
    }

}
