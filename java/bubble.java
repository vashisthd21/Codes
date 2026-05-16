import java.util.*;
public class bubble {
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
        System.out.print("Sorted Array is : ");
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
