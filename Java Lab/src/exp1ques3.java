import java.util.Arrays;

public class exp1ques3 {
    public static void moveZeros(int[] arr) {
        int nonZeroIndex = 0;


        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[nonZeroIndex] = arr[i];
                nonZeroIndex++;
            }
        }

        // Fill the remaining positions with zeros.
        while (nonZeroIndex < arr.length) {
            arr[nonZeroIndex] = 0;
            nonZeroIndex++;
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5 , 0,5,6,3,0,12};

        System.out.println("Original array: " + Arrays.toString(arr));

        moveZeros(arr);

        System.out.println("Array after moving zeros to the end: " + Arrays.toString(arr));
    }
}