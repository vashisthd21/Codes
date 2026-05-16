import java.lang.*;
import java.util.Scanner;

public class merge {
    public static void mergeArray(int[] arr, int start, int end) {
        int mid = (start + end) / 2;
        int len1 = mid - start + 1;
        int len2 = end - mid;
        int[] first = new int[len1];
        int[] second = new int[len2];
        int mainArrayIndex = start;

        for (int i = 0; i < len1; i++) {
            first[i] = arr[mainArrayIndex++];
        }
        mainArrayIndex = mid + 1;
        for (int i = 0; i < len2; i++) {
            second[i] = arr[mainArrayIndex++];
        }

        int index1 = 0;
        int index2 = 0;
        mainArrayIndex = start;

        while (index1 < len1 && index2 < len2) {
            if (first[index1] < second[index2]) {
                arr[mainArrayIndex++] = first[index1++];
            } else {
                arr[mainArrayIndex++] = second[index2++];
            }
        }

        while (index1 < len1) {
            arr[mainArrayIndex++] = first[index1++];
        }

        while (index2 < len2) {
            arr[mainArrayIndex++] = second[index2++];
        }
    }

    public static void mergeSort(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }
        int mid = (start + end) / 2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);
        mergeArray(arr, start, end);
    }

    public static void input(int[] arr, int size) {
        System.out.print("Enter the elements of array -------- \n");
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < size; i++) {
            System.out.print("arr[" + i + "] : ");
            arr[i] = input.nextInt();
        }
        input.close();

    }

    public static void display(int[] arr, int size) {
        System.out.print("Sorted Array After Merge sort is : ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");

        }
        System.out.print("\n");
    }

    public static void main(String[] args) {
        int[] arr = new int[50];
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int size = input.nextInt();
        int start = 0;
        input(arr, size);
        mergeSort(arr, start, size - 1);
        display(arr, size);
        input.close();

    }
}
