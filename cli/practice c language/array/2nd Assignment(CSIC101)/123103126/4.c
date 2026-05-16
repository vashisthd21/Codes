#include <stdio.h>
void duplicate_elements(int arr[], int size)
{
    int arr1[size];
    int c=0;
    for(int i=0;i<size;i++)
    {
        for(int j=i+1;j<size;j++)
        {
            if(arr[i]==arr[j])
            {
                arr1[c++]=arr[j];
            }
            break;
        }
    }
    printf(" Total number of duplicate elements found in the array is :%d\n",+c);
    printf("Duplicate elements are:\n");
    for(int i=0;i<+c;i++)
    {
        printf("%d ", arr1[i]);
    }
}
    
    void sorting_array(int arr[], int size)
    {
        printf("Sorted Array is:\n");
        int x;
        for(int i=0;i<size;i++)
        {
            for(int j=i+1;j<size;j++)
            {
                if(arr[i]>arr[j])
                {
                    x=arr[i];
                    arr[i]=arr[j];
                    arr[j]=x;
                }
            }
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
	printf("Array is:\n");
	for(int i=0;i<size;i++)
	{
	    printf("%d ",arr[i]);
	}
	printf("\n");
	sorting_array(arr,size);
    duplicate_elements(arr,size);

    return 0;
}