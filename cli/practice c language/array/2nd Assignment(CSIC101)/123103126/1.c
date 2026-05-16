#include<stdio.h>
void print_array(int arr1[], int size, int i)
{
	printf("Entered Array is:\n");
	for(i=0;i<size;i++)
	{
		printf("%d ",arr1[i]);
	}
	printf("\n");
}

void copy_array(int arr1[], int arr2[], int size, int i)
{
	printf("New Array is:\n");
	for(i=0;i<size;i++)
	{
		arr2[i]=arr1[size-1-i];
		printf("%d ", arr2[i]);
	}
}
int main(){
	int size,i;
	printf("Enter size of array:");
	scanf("%d", &size);
	int arr1[size];
	int arr2[size];
	for(i=0;i<size;i++)
	{
	printf("Enter element of arr1[%d]:\n",i);
	scanf("%d",&arr1[i]);
	}
	print_array(arr1,size,i);
	copy_array(arr1,arr2,size,i);
	return 0;
}