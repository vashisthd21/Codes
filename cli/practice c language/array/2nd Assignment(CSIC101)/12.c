#include <stdio.h>
void taking_input(int arr[], int size)
{
    for (int i=0;i<size;i++)
    {
        printf("Enter arr[%d]\n", i);
        scanf("%d", &arr[i]);
    }
}
void printArray(int arr[], int size)
{
    for (int i = 0; i < size; i++)
    {
        printf("%d ", arr[i]);
    }
    printf("\n");
}

void printing_frequency(int arr[], int size)
{
    int count[size];
    for (int i=0;i<size;i++)
    {
        count[i] = 0;
    }

    for (int i=0;i<size;i++)
    {
        for (int j=0;j<size;j++)
        {
            if (arr[i] == arr[j])
            {
                count[i]++;
            }
        }
    }

    for (int i=0;i<size;i++)
    {
        int flag = 1;
        for (int j=(i-1);j>-1;j--)
        {
            if (arr[j] == arr[i])
            {
                flag = 0;
                break;
            }
        }
        if (flag)
        {
            {
                printf("%d occurs %d times\n", arr[i], count[i]);
            }
        }
    }
}
int main()
{
    int size;
    printf("Enter size of array\n");
    scanf("%d", &size);
    int arr[size];
    taking_input(arr,size);
    printf("Array is :");
    printArray(arr,size);
    printing_frequency(arr,size);

    return 0;
}