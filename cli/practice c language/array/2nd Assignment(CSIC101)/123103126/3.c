#include <stdio.h>
void print_array(int arr[], int size)
{
	printf("Entered Array is:\n");
	for(int i=0;i<size;i++)
	{
		printf("%d ",arr[i]);
	}
	printf("\n");
}
void reverse_array(int arr[], int size)
{
    printf("Reverse Array is:\n");
    for(int i=size-1;i>=0;i--)
    {
        printf("%d ", arr[i]);
    }
    printf("\n");
}



int main()
{
    int size;
	printf("Enter size of array:");
	scanf("%d", &size);
	int arr[size];
	for(int i=0;i<size;i++)
	{
	printf("Enter element of arr[%d]:\n",i);
	scanf("%d",&arr[i]);
	}
    print_array(arr,size);
    reverse_array(arr,size);
    return 0;
}