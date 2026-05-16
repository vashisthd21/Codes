import java.util.*;

public class insert {
    public static void insertionSort(int[] arr,int size){
        int i, key, j;
	for (i = 1; i < size; i++) 
	{
		key = arr[i];
		j = i - 1;

		while (j >= 0 && arr[j] > key) 
		{
			arr[j + 1] = arr[j];
			j = j - 1;
		}
		arr[j + 1] = key;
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
        System.out.print("Sorted Array After Insertion sort is : ");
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
        insertionSort(arr,size);
        display(arr,size);
        input.close();
        
    }
}
