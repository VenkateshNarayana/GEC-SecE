
/*
Author :
Date   : 19-01-26
Using standard libraries to complete the task of computing storage
capacity of byte datatype
*/
import java.lang.Math;

public class ByteCapacity {
    public static void main(String[] args) {
        double byteSize;
        byteSize = 1 * (Math.pow(2, 0)) + 1 * (Math.pow(2, 1)) + 1 * (Math.pow(2, 2)) + 1 * (Math.pow(2, 3))
                + 1 * (Math.pow(2, 4)) + 1 * (Math.pow(2, 5)) + 1 * (Math.pow(2, 6)) + 1 * (Math.pow(2, 7));
        System.out.println("Byte Max Capacity :" + byteSize);
    }

}
