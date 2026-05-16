// import java.util.*;
// public class first {
//     // public static int factorial(int num){
//     //     if(num == 0){
//     //         return 1;
//     //     }
//     //     else{
//     //         return num*factorial(num-1);
//     //     }
//     // }
//     public static void main(String[] args) {
//         // System.out.print("Enter the number : ");
//         // Scanner sc = new Scanner(System.in);
//         // int num = sc.nextInt();
//         // int fact = factorial(num);
//         // System.out.print("Factorial of "+num+" is :"+fact);
//         System.out.print("Enter your string: ");
//         Scanner input = new Scanner(System.in);
//         String str = input.nextLine();
//         int len = str.length();
//         System.out.print("Input is : "+str+"\n");
//         System.out.print("Length of string is : "+len +"\n");

//     }
// }

import java.util.*;
public class first {
    public static void selecionSort(int[] arr,int size){
        for(int i=0;i<size;i++){
            int min = arr[i];
            int index = i;
            for(int j=i+1;j<size;j++){
                if(arr[j] < min){
                    min = arr[j];
                    index = j;
                }
            }
            int temp = arr[index];
            arr[index] = arr[i];
            arr[i] = temp;
        }
    }
    public static void input(int[] arr,int size){
        System.out.print("Enter the elements of array -------- \n");
        Scanner input = new Scanner(System.in);
        for(int i=0;i<size;i++){
        System.out.print("arr["+i+"] : ");
            arr[i] = input.nextInt();
        }
        input.close();
        
    }
    public static void display(int[] arr,int size){
        System.out.print("Array is : ");
        for(int i =0;i<size;i++){
            System.out.print(arr[i]+" ");

        }
        System.out.print("\n");
    }
    public static void main(String[] args){
        int[] arr = new int[50];
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int size = input.nextInt();
        input(arr,size);
        selecionSort(arr,size);
        display(arr,size);
        input.close();
    }
}
