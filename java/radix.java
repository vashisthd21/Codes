import java.util.Scanner;
import java.lang.*;
public class radix{
    public static int max(int[] arr, int size){
        int max_val = arr[0];
        for (int i =0;i<size;i++){
            if (arr[i] > max_val)
                    max_val = arr[i];
        }
        return max_val;
    }
    public static void sort(int[] arr,int size,int exp){
        int[] new_arr = new int[50];
        for(int i =0;i<size;i++){
            new_arr[i] = (arr[i] / exp)%10;
        }
        for(int i =0;i<size;i++){
            for(int j=i;j<size;j++){
                if(new_arr[i] > new_arr[j]){
                    int temp = new_arr[i];
                    new_arr[i] = new_arr[j];
                    new_arr[j] = temp;
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

    }
    public static void radixSort(int[] arr,int size){
        int value = max(arr,size);
        for(int i =1;value/i > 0;i*=10){
            sort(arr,size,i);
        }
    }
    public static void input(int[] arr,int size){
        System.out.print("Enter elements of array ---- \n");
        try (Scanner input = new Scanner(System.in)) {
            for (int i =0;i< size;i++){
                System.out.print("arr[" + i + "] : ");
                arr[i] = input.nextInt();
            }
        }
    }
    public static void display(int[] arr, int size) {
        System.out.print("Sorted Array After applying Radix-sort Algo is : ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");

        }
        System.out.print("\n");
    }
    public static void main(String[] args) {
        int[] arr = new int[50];
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the size of array : ");
            int size = input.nextInt();
            input(arr,size);
            radixSort(arr,size);
            display(arr,size);
        }
    }
}