import java.util.*;
public class quick {
    public static int pivotElement(int[] arr,int start,int end){
        int pivot = arr[start];
        int count = 0;
        for(int i = start+1;i<=end;i++){
            if(arr[i] <=pivot) {
                count++; 
            }
        }
        int pivotIndex = start+count;
        int temp = arr[pivotIndex];
        arr[pivotIndex] = arr[start];
        arr[start] = temp;

        int i = start,j=end;
        while(i < pivotIndex && j > pivotIndex) {

            while(arr[i] <= pivot) 
            {
                i++;
            }
    
            while(arr[j] > pivot) {
                j--;
            }
    
            if(i < pivotIndex && j > pivotIndex) {
                int tempElement = arr[i];
                arr[i] = arr[j];
                arr[j] = tempElement;
                i++;
                j--;
            }
    
        }
        return pivotIndex;
    }
    public static void quickSort(int[] arr,int start,int end){
        if(start >= end){
            return ;
        }
        int p = pivotElement(arr,start,end);
        quickSort(arr,start,p-1);
        quickSort(arr,p+1,end);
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
        System.out.print("Sorted Array After Quick sort is : ");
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
        int start = 0;
        input(arr,size);
        quickSort(arr,start,size-1);
        display(arr,size);
        input.close();
    }
}
