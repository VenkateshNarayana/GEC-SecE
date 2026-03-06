public class ArrayReverse {
    public static void main(String[] args) {
        int[] array1 = { 5, 2, 6, 8, 9 };
        int start, end;
        System.out.println("Original Array" + java.util.Arrays.toString(array1));
        for (start = 0, end = array1.length - 1; start < end; start++, end--) {
            // swap
            int temp = array1[start];
            array1[start] = array1[end];
            array1[end] = temp;
        }
        System.out.println("Reverse of Array" + java.util.Arrays.toString(array1));
    }
}
