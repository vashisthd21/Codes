import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Experiment1 {
    public static int input(int[] arr) {
        Scanner cr = new Scanner(System.in);
        int input = 0, i = 0;

        System.out.println("Enter even integers (-1 to stop):");
        while (true) {
            input = cr.nextInt();
            if (input == -1) {
                break;
            }
            if (input % 2 == 0) {
                arr[i] = input;
                i++;
            } else {
                System.out.println("Please enter only even integers.");
            }
        }
        return i;
    }

    public static void display(int[] arr, int size, Map<Integer, Integer> map) {
        // Count occurrences
        for (int i = 0; i < size; i++) {
            int num = arr[i];
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Print occurrences
        System.out.println("Occurrences of each integer:");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println("Number " + entry.getKey() + ": " + entry.getValue() + " times");
        }
    }

    public static void main(String[] args) {
        int[] arr = new int[50];
        int size = input(arr);
        Map<Integer, Integer> map = new HashMap<>();
        display(arr, size, map);
    }
}
