#include<stdio.h>
void swap(int* x,int* y){
	int temp = *x;
	*x = *y;
	*y = temp;
}
void insertionSort(int arr[50],int size){
	int i,j,key;
	for(i=0;i<size;i++){
		key = arr[i];
		j= i - 1;
		while(j>= 0 && arr[j] > key){
			arr[j+1] = arr[j];
			j--;
		}
		arr[j+1] = key;
	}
}
void input(int arr[50],int n){
	int i ;
	for(i=0;i<n;i++){
		printf("Element at index[%d] : ",i);
		scanf("%d",&arr[i]);
	}
}
void display(int arr[50],int n){
	int i;
	for(i = 0;i<n;i++){
		printf("%d ",arr[i]);
	}
}
int main(){
	int arr[50];
	int terms;
	printf("Enter no. of elements in array : ");
	scanf("%d",&terms);
	input(arr,terms);
	insertionSort(arr,terms);
	printf("Sorted array is : ");
	display(arr,terms);
	return 0;
}
