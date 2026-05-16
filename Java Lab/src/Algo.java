import java.util.Arrays;
import java.util.Scanner;

public class Algo {
    public static void input(int[] arr,int size){
        for(int i = 0;i < size ;i++){
            Scanner inputnum = new Scanner(System.in);
            int data = inputnum.nextInt();
            arr[i] = data;
        }
    }
    public static int maxSubArraySum(int[] arr) {
            int maxi = Integer.MIN_VALUE, maxEndingHere = 0;

            for (int i = 0; i < arr.length; i++) {
                maxEndingHere += arr[i];

                maxi = Math.max(maxi, maxEndingHere);

                maxEndingHere = Math.max(maxEndingHere, 0);
            }
            return maxi;
        }
        public static void main(String[] args) {
            int[] arr = new int[50];
            Scanner inputSize = new Scanner(System.in);
            System.out.print("Enter a size of array : ");
            int size = inputSize.nextInt();
            input(arr,size);
            System.out.println("Maximum contiguous sum is " + maxSubArraySum(arr));
        }
    }


