#include<stdio.h>
void input(int arr[50],int n){
    printf("Enter the values \n");
    for(int i=0;i<n;i++){
        printf("arr[%d] : ",i);
        scanf("%d",&arr[i]);
    }
}
int max(int* arr,int size){
    int max = arr[0];
    for(int i =0;i<size;i++){
        if(arr[i]>max){
            max = arr[i];
        }
    }
    return max;
}
void sort(int* arr,int size,int exp){
    int new_arr[size];
    for(int i =0;i<size;i++){
        new_arr[i] = (arr[i] / exp)%10;
    }
    for (int i = 1; i < size; i++) 
	{
		int key = new_arr[i];
        int key2 = arr[i];
		int j = i - 1;

		while (j >= 0 && new_arr[j] > key) 
		{
            new_arr[j+1] = new_arr[j];
			arr[j + 1] = arr[j];
			j = j - 1;
		}
        new_arr[j+1] = key;
		arr[j + 1] = key2;
	}
}
void radix_sort(int* arr,int size){
    int max_val = max(arr,size);
    for(int exp = 1; (max_val / exp )> 0;exp *= 10){
        sort(arr,size,exp);
    }
}
void print(int arr[50],int n){
    printf("Array is : ");
    for(int i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
int main(){
    int arr[50],size;
    printf("Enter the size of array : ");
    scanf("%d",&size);
    input(arr,size);
    print(arr,size);
    radix_sort(arr,size);
    printf("Sorted ");
    print(arr,size);
} 