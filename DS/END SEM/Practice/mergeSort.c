#include<stdio.h>
void swap(int* x,int* y){
	int temp = *x;
	*x = *y;
	*y = temp;
}
void merge(int *arr, int s, int e) {

    int mid = (s+e)/2,i;

    int len1 = mid - s + 1;
    int len2 = e - mid;

    int first[len1];
    int second[len2];

    //copy values
    int mainArrayIndex = s;
    for(i=0; i<len1; i++) {
        first[i] = arr[mainArrayIndex++];
    }

    mainArrayIndex = mid+1;
    for(i=0; i<len2; i++) {
        second[i] = arr[mainArrayIndex++];
    }

    //merge 2 sorted arrays     
    int index1 = 0;
    int index2 = 0;
    mainArrayIndex = s;

    while(index1 < len1 && index2 < len2) {
        if(first[index1] < second[index2]) {
            arr[mainArrayIndex++] = first[index1++];
        }
        else{
            arr[mainArrayIndex++] = second[index2++];
        }
    }   

    while(index1 < len1) {
        arr[mainArrayIndex++] = first[index1++];
    }

    while(index2 < len2 ) {
        arr[mainArrayIndex++] = second[index2++];
    }


}

void mergeSort(int *arr, int s, int e) {

    //base case
    if(s >= e) {
        return;
    }
    
    int mid = (s+e)/2;

    //left part sort karna h 
    mergeSort(arr, s, mid);
    
    //right part sort karna h 
    mergeSort(arr, mid+1, e);

    //merge
    merge(arr, s, e);

}
void input(int *arr,int n){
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
	mergeSort(arr,0,terms);
	printf("Sorted array is : ");
	display(arr,terms);
	return 0;
}
