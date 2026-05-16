#include<stdio.h>
void swap(int* x,int* y){
	int temp = *x;
	*x = *y;
	*y = temp;
}
void selectionSort(int arr[50],int size){
	int i,j,min,index;
	for(i=0;i<size-1;i++){
		min = arr[i];
		index = i;
		for(j=i+1;j<size;j++){
			if(min>arr[j]){
				min = arr[j];
				index = j;
			}
		}
		swap(&arr[i],&arr[index]);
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
	selectionSort(arr,terms);
	printf("Sorted array is : ");
	display(arr,terms);
	return 0;
}
